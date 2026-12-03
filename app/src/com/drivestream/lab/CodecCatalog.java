package com.drivestream.lab;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Read real AVC YUV capability for the actual local encoder input path. */
final class CodecCatalog {
    static List<MediaCodecInfo> encoders(int w,int h,int fps){
        List<MediaCodecInfo> result=new ArrayList<>();
        for(MediaCodecInfo info:new MediaCodecList(MediaCodecList.REGULAR_CODECS).getCodecInfos()){
            if(!info.isEncoder())continue;
            try{
                MediaCodecInfo.CodecCapabilities c=info.getCapabilitiesForType("video/avc");
                boolean flexible=false;
                for(int f:c.colorFormats)if(f==MediaCodecInfo.CodecCapabilities.COLOR_FormatYUV420Flexible)flexible=true;
                if(flexible&&c.getVideoCapabilities().areSizeAndRateSupported(w,h,fps))result.add(info);
            }catch(RuntimeException ignored){}
        }
        result.sort(Comparator.comparing((MediaCodecInfo i)->!i.isHardwareAccelerated()).thenComparing(MediaCodecInfo::getName));
        return result;
    }
    static boolean supported(int w,int h,int fps){return !encoders(w,h,fps).isEmpty();}
}
