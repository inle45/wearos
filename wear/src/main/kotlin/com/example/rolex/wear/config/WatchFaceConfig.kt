package com.example.rolex.wear.config

import android.graphics.Color

object WatchFaceConfig {
    // Colors
    const val DIAL_BACKGROUND = "#1a1a1a"
    const val DIAL_TEXT = Color.WHITE
    const val HANDS_HOUR = 0xffe8e8e8.toInt()
    const val HANDS_MINUTE = 0xfff5f5f5.toInt()
    const val HANDS_SECOND = Color.RED
    const val HANDS_CENTER = Color.WHITE
    const val ACCENT_GOLD = 0xffd4af37.toInt()
    const val HOUR_MARKERS = Color.WHITE
    const val TICK_MARKS = 0xffcccccc.toInt()

    // Ambient mode
    const val AMBIENT_BACKGROUND = Color.BLACK
    const val AMBIENT_HANDS = 0xff666666.toInt()

    // Hand proportions (as percentage of radius)
    const val HAND_LENGTH_HOUR = 0.4f
    const val HAND_LENGTH_MINUTE = 0.55f
    const val HAND_LENGTH_SECOND = 0.60f

    const val HAND_WIDTH_HOUR = 8f
    const val HAND_WIDTH_MINUTE = 6f
    const val HAND_WIDTH_SECOND = 3f

    // Text sizes
    const val TEXT_SIZE_HOUR_MARKERS = 24f
    const val TEXT_SIZE_DATE = 14f

    // Center circle
    const val CENTER_CIRCLE_RADIUS = 4f

    // Complication configuration
    const val NUM_COMPLICATIONS = 4
    const val COMPLICATION_RADIUS = 30f

    // Draw options
    const val DRAW_SECONDS = true
    const val DRAW_HOUR_MARKERS = true
    const val DRAW_TICK_MARKS = true
    const val DRAW_DATE_WINDOW = true
    const val DRAW_CENTER_CIRCLE = true

    // Animation frame rate
    const val FPS_NORMAL = 60
    const val FPS_AMBIENT = 1

    // Hand gap from center circle
    const val HAND_GAP = 12f
}
