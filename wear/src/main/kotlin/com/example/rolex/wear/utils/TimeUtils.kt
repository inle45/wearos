package com.example.rolex.wear.utils

import java.util.Calendar

object TimeUtils {
    fun getHourAngle(calendar: Calendar): Float {
        val hour = calendar.get(Calendar.HOUR)
        val minute = calendar.get(Calendar.MINUTE)
        return (hour * 30f) + (minute * 0.5f)
    }

    fun getMinuteAngle(calendar: Calendar): Float {
        val minute = calendar.get(Calendar.MINUTE)
        val second = calendar.get(Calendar.SECOND)
        return (minute * 6f) + (second * 0.1f)
    }

    fun getSecondAngle(calendar: Calendar): Float {
        val second = calendar.get(Calendar.SECOND)
        return second * 6f
    }

    fun getDateOfMonth(calendar: Calendar): Int {
        return calendar.get(Calendar.DAY_OF_MONTH)
    }

    fun getDayOfWeek(calendar: Calendar): String {
        val daysOfWeek = arrayOf("SUN", "MON", "TUE", "WED", "THU", "FRI", "SAT")
        return daysOfWeek[calendar.get(Calendar.DAY_OF_WEEK) - 1]
    }

    fun isAmbientMode(calendar: Calendar): Boolean {
        return false
    }

    fun rotateAngleToPoint(angle: Float, radius: Float, centerX: Float, centerY: Float): Pair<Float, Float> {
        val radians = Math.toRadians(angle.toDouble())
        val x = centerX + (radius * Math.sin(radians)).toFloat()
        val y = centerY - (radius * Math.cos(radians)).toFloat()
        return Pair(x, y)
    }
}
