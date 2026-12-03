# CarLife protocol reference inventory

Reference-only, not compiled into the DriveStream APK. These are wire/schema definitions, not vendor authorization credentials, signing material, identity values or authentication implementation. Existing authentication and handshake source is unchanged.

## Baidu historical vehicle source
Source: https://github.com/hp8crn9vmd-code/carlife/tree/f9522db31a5244b89a2f3f555b2e0ad882b48674
Original tree: CarLife-Vehicle-Lib/LibSource/protobuf/proto/
54 original .proto files, Apache-2.0 license preserved in baidu/LICENSE. Original and imported Git blob identifiers recorded in schema-inventory.tsv (54/54 identical). CommonParams message constants extracted from literal MSG_ integer declarations in CarLife-Android-Vehicle/src/com/baidu/carlifevehicle/CommonParams.java; commonparams-message-ids.tsv contains 183 entries.

## HeadSwap extended definitions
Source: https://github.com/hp8crn9vmd-code/headswap/tree/9d7d052b06b9e431ce1571e42f06eed01367897d/android/app/src/main/java/com/yegorkapomidorka/headswap
GPL-3.0 (repository LICENSE). Ch and Msg declarations extracted from Protocol.kt; Schema/FieldDef/Schemas declarations extracted from Proto.kt. Reference Kotlin files are not part of app/src. The newer observed field definitions are not assumed to be official Baidu schemas. Definitions do not imply compatibility or support; e.g. newer DeviceInfo fields 24–26, expanded touch and feature configuration, and content encryption require separate verification.

No private keys, certificates, actual tokens, generated authentication response, or authentication code imported. No runtime changes. Further integration only with validated schema compatibility and existing authorization boundaries.
