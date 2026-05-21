# Rolex Watch Face ProGuard Rules

# Keep Android classes
-keep public class * extends android.app.Activity
-keep public class * extends android.app.Service
-keep public class * extends android.content.BroadcastReceiver
-keep public class * extends android.content.ContentProvider

# Keep Watch Face Service
-keep class com.example.rolex.wear.watchface.** { *; }
-keep class androidx.wear.watchface.** { *; }

# Keep Kotlin metadata
-keepclassmembers class kotlin.Metadata {
  public <methods>;
}

# Keep Kotlin coroutines
-keepclassmembers class kotlinx.coroutines.** { *; }

# Remove logging
-assumenosideeffects class android.util.Log {
  public static *** d(...);
  public static *** v(...);
  public static *** i(...);
}
