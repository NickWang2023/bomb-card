# 炸弹卡片APP ProGuard 规则

# 保留 Compose 相关
-keep class androidx.compose.** { *; }
-keep class androidx.compose.material3.** { *; }
-keep class androidx.compose.ui.** { *; }

# 保留 DataStore 相关
-keepclassmembers class * extends androidx.datastore.preferences.protobuf.GeneratedMessageLite {
    <fields>;
}

# 保留 Kotlin 协程
-keep class kotlinx.coroutines.** { *; }

# 保留 Kotlin 序列化
-keepattributes *Annotation*
-keepattributes Signature
-keepattributes Exceptions
-keepattributes InnerClasses
-keepattributes EnclosingMethod

# 保留 Activity 和组件
-keep public class * extends android.app.Activity
-keep public class * extends android.app.Application

# 移除日志
-assumenosideeffects class android.util.Log {
    public static int v(...);
    public static int d(...);
    public static int i(...);
    public static int w(...);
    public static int e(...);
}
