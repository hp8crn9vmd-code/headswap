// Reference excerpt, HeadSwap GPL-3.0, upstream 9d7d052b06b9e431ce1571e42f06eed01367897d
package com.yegorkapomidorka.headswap

enum class Kind { INT, BOOL, STR, MSG, BYTES }

class FieldDef(val name: String, val kind: Kind, val sub: Schema? = null)

/** Описание сообщения только для красивого вывода в лог (имена полей). */
class Schema(val name: String, val fields: Map<Int, FieldDef>)

private fun int(n: String) = FieldDef(n, Kind.INT)
private fun bool(n: String) = FieldDef(n, Kind.BOOL)
private fun str(n: String) = FieldDef(n, Kind.STR)

private fun schema(name: String, vararg f: Pair<Int, FieldDef>) = Schema(name, f.toMap())

object Schemas {
    val protocolVersion = schema("CarlifeProtocolVersion", 1 to int("majorVersion"), 2 to int("minorVersion"))
    val matchStatus = schema("CarlifeProtocolVersionMatchStatus", 1 to int("matchStatus"))
    val videoEncoderInfo = schema("CarlifeVideoEncoderInfo", 1 to int("width"), 2 to int("height"), 3 to int("frameRate"))
    val videoFrameRate = schema("CarlifeVideoFrameRate", 1 to int("frameRate"))
    val authenRequest = schema("CarlifeAuthenRequest", 1 to str("randomValue"))
    val authenResponse = schema("CarlifeAuthenResponse", 1 to str("encryptValue"))
    val authenResult = schema("CarlifeAuthenResult", 1 to bool("authenResult"))
    val btStartIdentifyReq = schema("CarlifeBTStartIdentifyReq", 1 to str("address"))
    val btIdentifyResultInd = schema("CarlifeBTIdentifyResultInd", 1 to int("status"), 2 to str("address"))
    val moduleStatus = schema("CarlifeModuleStatus", 1 to int("moduleID"), 2 to int("statusID"))
    val moduleStatusList = schema(
        "CarlifeModuleStatusList",
        1 to int("cnt"), 2 to FieldDef("moduleStatus", Kind.MSG, moduleStatus)
    )
    val featureConfig = schema("CarlifeFeatureConfig", 1 to str("key"), 2 to int("value"))
    val featureConfigList = schema(
        "CarlifeFeatureConfigList",
        1 to int("cnt"), 2 to FieldDef("featureConfig", Kind.MSG, featureConfig),
        3 to bool("huBtAudioSupport"), 4 to str("huBtName"), 5 to str("huBtMAC")
    )
    val touchAction = schema(
        "CarlifeTouchAction",
        1 to int("action"), 2 to int("x"), 3 to int("y"), 4 to int("pointerx"), 5 to int("pointery")
    )
    val touchPoint = schema("CarlifeTouchSinglePoint", 1 to int("x"), 2 to int("y"), 3 to int("pointerx"), 4 to int("pointery"))
    val hardKey = schema("CarlifeCarHardKeyCode", 1 to int("keycode"))
    val connectException = schema("CarlifeConnectException", 1 to int("exceptionType"))
    val errorCode = schema("CarlifeErrorCode", 1 to str("errorCode"))
    val gearInfo = schema("CarlifeGearInfo", 1 to int("gear"))
    val musicInit = schema("CarlifeMusicInit", 1 to int("sampleRate"), 2 to int("channelConfig"), 3 to int("sampleFormat"))
    val btPairInfo = schema(
        "CarlifeBTPairInfo",
        1 to str("address"), 2 to str("passKey"), 3 to str("hash"), 4 to str("randomizer"),
        5 to str("uuid"), 6 to str("name"), 7 to int("status")
    )
    val statisticsInfo = schema(
        "CarlifeStatisticsInfo",
        1 to str("cuid"), 2 to str("versionName"), 3 to int("versionCode"), 4 to str("channel"),
        5 to int("connectCount"), 6 to int("connectSuccessCount"), 7 to int("connectTime"), 8 to str("crashLog")
    )
    val deviceInfo = schema(
        "CarlifeDeviceInfo",
        1 to str("os"), 2 to str("board"), 3 to str("bootloader"), 4 to str("brand"), 5 to str("cpu_abi"),
        6 to str("cpu_abi2"), 7 to str("device"), 8 to str("display"), 9 to str("fingerprint"),
        10 to str("hardware"), 11 to str("host"), 12 to str("cid"), 13 to str("manufacturer"),
        14 to str("model"), 15 to str("product"), 16 to str("serial"), 17 to str("codename"),
        18 to str("incremental"), 19 to str("release"), 20 to str("sdk"), 21 to int("sdk_int"),
        22 to str("token"), 23 to str("btaddress"), 24 to str("carlifeversion"), 25 to int("carlifeType"),
        26 to str("year")
    )
    val subscribeInfo = schema(
        "CarlifeSubscribeMobileCarLifeInfo",
        1 to int("moduleID"), 2 to bool("supportFlag"), 3 to int("frequency")
    )
    val subscribeList = schema(
        "CarlifeSubscribeMobileCarLifeInfoList",
        1 to int("cnt"), 2 to FieldDef("subscribemobileCarLifeInfo", Kind.MSG, subscribeInfo)
    )
    val themeState = schema("CarlifeThemeState", 1 to int("themeModes"))
    val mediaInfo = schema(
        "CarlifeMediaInfo",
        1 to str("source"), 2 to str("song"), 3 to str("artist"), 4 to str("album"),
        5 to FieldDef("albumArt", Kind.BYTES), 6 to int("duration"), 7 to int("playlistNum"), 8 to str("songId"), 9 to int("mode")
    )
    val mediaProgressBar = schema("CarlifeMediaProgressBar", 1 to int("progressBar"))

    /** Поле 6: в 8.6.7 bytes turnIconData, в refs (apollo/CarProjection) int32 time; рендер по wire-type. */
    val naviNextTurnInfo = schema(
        "CarlifeNaviNextTurnInfo",
        1 to int("action"), 2 to int("nextTurn"), 3 to str("roadName"), 4 to int("totalDistance"),
        5 to int("remainDistance"), 6 to FieldDef("time|turnIconData", Kind.BYTES)
    )

    /** type сообщения -> схема тела. */
    val byType: Map<Int, Schema> = mapOf(
        Msg.HU_PROTOCOL_VERSION to protocolVersion,
        Msg.PROTOCOL_VERSION_MATCH_STATUS to matchStatus,
        Msg.HU_INFO to deviceInfo,
        Msg.MD_INFO to deviceInfo,
        Msg.HU_BT_OOB_INFO to btPairInfo,
        Msg.MD_BT_OOB_INFO to btPairInfo,
        Msg.VIDEO_ENCODER_INIT to videoEncoderInfo,
        Msg.VIDEO_ENCODER_INIT_DONE to videoEncoderInfo,
        Msg.VIDEO_ENCODER_FRAME_RATE_CHANGE to videoFrameRate,
        Msg.VIDEO_ENCODER_FRAME_RATE_CHANGE_DONE to videoFrameRate,
        Msg.MODULE_STATUS to moduleStatusList,
        Msg.STATISTIC_INFO to statisticsInfo,
        Msg.MODULE_CONTROL to moduleStatus,
        Msg.GEAR_INFO to gearInfo,
        Msg.CONNECT_EXCEPTION to connectException,
        Msg.CARLIFE_DATA_SUBSCRIBE to subscribeList,
        Msg.CARLIFE_DATA_SUBSCRIBE_DONE to subscribeList,
        Msg.CARLIFE_DATA_SUBSCRIBE_START to subscribeList,
        Msg.CARLIFE_DATA_SUBSCRIBE_STOP to subscribeList,
        Msg.MEDIA_INFO to mediaInfo,
        Msg.MEDIA_PROGRESS_BAR to mediaProgressBar,
        Msg.NAVI_NEXT_TURN_INFO to naviNextTurnInfo,
        Msg.CHANGE_MD_THEME to themeState,
        Msg.RESPONSE_MD_THEME_STATE to themeState,
        Msg.HU_AUTHEN_REQUEST to authenRequest,
        Msg.MD_AUTHEN_RESPONSE to authenResponse,
        Msg.HU_AUTHEN_RESULT to authenResult,
        Msg.MD_AUTHEN_RESULT to authenResult,
        Msg.BT_START_IDENTIFY_REQ to btStartIdentifyReq,
        Msg.BT_IDENTIFY_RESULT_IND to btIdentifyResultInd,
        Msg.HU_FEATURE_CONFIG_RESPONSE to featureConfigList,
        Msg.ERROR_CODE to errorCode,
        Msg.MEDIA_INIT to musicInit,
        Msg.TTS_INIT to musicInit,
        Msg.VR_INIT to musicInit,
        Msg.TOUCH_ACTION to touchAction,
        Msg.TOUCH_ACTION_BEGIN to touchPoint,
        Msg.TOUCH_ACTION_DOWN to touchPoint,
        Msg.TOUCH_ACTION_UP to touchPoint,
        Msg.TOUCH_ACTION_MOVE to touchPoint,
        Msg.TOUCH_SINGLE_CLICK to touchPoint,
        Msg.TOUCH_DOUBLE_CLICK to touchPoint,
        Msg.TOUCH_LONG_PRESS to touchPoint,
        Msg.TOUCH_ACTION_POINTER_DOWN to touchPoint,
        Msg.TOUCH_ACTION_POINTER_UP to touchPoint,
        Msg.TOUCH_ACTION_OTHERPOINTER_UP to touchPoint,
        Msg.TOUCH_CAR_HARD_KEY_CODE to hardKey,
    )
}
