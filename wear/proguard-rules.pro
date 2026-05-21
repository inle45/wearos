# Rolex Watch Face ProGuard Rules

# Keep Watch Face Service and related classes
-keep public class * extends androidx.wear.watchface.CanvasWatchFaceService
-keep class com.example.rolex.wear.** { *; }
-keep class androidx.wear.watchface.** { *; }

# Keep Android classes
-keep public class * extends android.app.Service
-keep public class * extends android.content.BroadcastReceiver

# Keep Kotlin metadata
-keepclassmembers class kotlin.Metadata {
  public <methods>;
}

# Keep Paint and Canvas related classes
-keep class android.graphics.** { *; }

# Remove logging
-assumenosideeffects class android.util.Log {
  public static *** d(...);
  public static *** v(...);
  public static *** i(...);
}
