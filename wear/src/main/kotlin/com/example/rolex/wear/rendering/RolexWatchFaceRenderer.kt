package com.example.rolex.wear.rendering

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Rect
import android.graphics.Color
import com.example.rolex.wear.config.WatchFaceConfig
import com.example.rolex.wear.utils.TimeUtils
import java.util.Calendar
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.min

class RolexWatchFaceRenderer {
    private var centerX: Float = 0f
    private var centerY: Float = 0f
    private var radius: Float = 0f

    private val paintDialBackground = Paint().apply {
        color = Color.parseColor(WatchFaceConfig.DIAL_BACKGROUND)
        isAntiAlias = true
        style = Paint.Style.FILL
    }

    private val paintHourMarkers = Paint().apply {
        color = WatchFaceConfig.HOUR_MARKERS
        isAntiAlias = true
        style = Paint.Style.STROKE
        strokeWidth = 2f
        textSize = WatchFaceConfig.TEXT_SIZE_HOUR_MARKERS
        textAlign = Paint.Align.CENTER
        typeface = android.graphics.Typeface.DEFAULT_BOLD
    }

    private val paintTickMarks = Paint().apply {
        color = WatchFaceConfig.TICK_MARKS
        isAntiAlias = true
        style = Paint.Style.STROKE
        strokeWidth = 1f
    }

    private val paintHandHour = Paint().apply {
        color = WatchFaceConfig.HANDS_HOUR
        isAntiAlias = true
        style = Paint.Style.FILL
        strokeWidth = WatchFaceConfig.HAND_WIDTH_HOUR
        strokeCap = Paint.Cap.ROUND
    }

    private val paintHandMinute = Paint().apply {
        color = WatchFaceConfig.HANDS_MINUTE
        isAntiAlias = true
        style = Paint.Style.FILL
        strokeWidth = WatchFaceConfig.HAND_WIDTH_MINUTE
        strokeCap = Paint.Cap.ROUND
    }

    private val paintHandSecond = Paint().apply {
        color = WatchFaceConfig.HANDS_SECOND
        isAntiAlias = true
        style = Paint.Style.FILL
        strokeWidth = WatchFaceConfig.HAND_WIDTH_SECOND
        strokeCap = Paint.Cap.ROUND
    }

    private val paintCenterCircle = Paint().apply {
        color = WatchFaceConfig.HANDS_CENTER
        isAntiAlias = true
        style = Paint.Style.FILL
    }

    private val paintDate = Paint().apply {
        color = WatchFaceConfig.HOUR_MARKERS
        isAntiAlias = true
        style = Paint.Style.FILL
        textSize = WatchFaceConfig.TEXT_SIZE_DATE
        textAlign = Paint.Align.CENTER
        typeface = android.graphics.Typeface.DEFAULT
    }

    fun onSurfaceChanged(width: Int, height: Int) {
        centerX = width / 2f
        centerY = height / 2f
        radius = min(width, height) / 2f - 10f
    }

    fun draw(canvas: Canvas, calendar: Calendar, isAmbientMode: Boolean) {
        drawDialBackground(canvas)
        drawTickMarks(canvas)
        drawHourMarkers(canvas)
        drawDateWindow(canvas, calendar)

        val hourAngle = TimeUtils.getHourAngle(calendar)
        val minuteAngle = TimeUtils.getMinuteAngle(calendar)
        val secondAngle = TimeUtils.getSecondAngle(calendar)

        drawHand(canvas, hourAngle, radius * WatchFaceConfig.HAND_LENGTH_HOUR, paintHandHour)
        drawHand(canvas, minuteAngle, radius * WatchFaceConfig.HAND_LENGTH_MINUTE, paintHandMinute)

        if (!isAmbientMode && WatchFaceConfig.DRAW_SECONDS) {
            drawHand(canvas, secondAngle, radius * WatchFaceConfig.HAND_LENGTH_SECOND, paintHandSecond)
        }

        if (WatchFaceConfig.DRAW_CENTER_CIRCLE) {
            canvas.drawCircle(centerX, centerY, WatchFaceConfig.CENTER_CIRCLE_RADIUS, paintCenterCircle)
        }
    }

    private fun drawDialBackground(canvas: Canvas) {
        canvas.drawCircle(centerX, centerY, radius, paintDialBackground)

        val outlineStroke = Paint().apply {
            color = WatchFaceConfig.TICK_MARKS
            isAntiAlias = true
            style = Paint.Style.STROKE
            strokeWidth = 2f
        }
        canvas.drawCircle(centerX, centerY, radius, outlineStroke)
    }

    private fun drawTickMarks(canvas: Canvas) {
        val tickRadius = radius * 0.95f
        val tickInnerRadius = radius * 0.90f

        for (i in 0 until 60) {
            val angle = (i * 6f)
            val radians = Math.toRadians(angle.toDouble())

            val startX = centerX + tickInnerRadius * sin(radians).toFloat()
            val startY = centerY - tickInnerRadius * cos(radians).toFloat()

            val endX = centerX + tickRadius * sin(radians).toFloat()
            val endY = centerY - tickRadius * cos(radians).toFloat()

            if (i % 5 != 0) {
                canvas.drawLine(startX, startY, endX, endY, paintTickMarks)
            }
        }
    }

    private fun drawHourMarkers(canvas: Canvas) {
        val markers = arrayOf("XII", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI")
        val markerRadius = radius * 0.75f

        for (i in 0 until 12) {
            val angle = (i * 30f)
            val radians = Math.toRadians(angle.toDouble())

            val x = centerX + markerRadius * sin(radians).toFloat()
            val y = centerY - markerRadius * cos(radians).toFloat() + paintHourMarkers.textSize / 3

            canvas.drawText(markers[i], x, y, paintHourMarkers)
        }
    }

    private fun drawDateWindow(canvas: Canvas, calendar: Calendar) {
        val date = TimeUtils.getDateOfMonth(calendar)
        val dateX = centerX
        val dateY = centerY + radius * 0.55f

        val windowPaint = Paint().apply {
            color = Color.parseColor("#2a2a2a")
            isAntiAlias = true
            style = Paint.Style.FILL
        }

        canvas.drawRect(dateX - 20, dateY - 15, dateX + 20, dateY + 15, windowPaint)

        canvas.drawText(
            String.format("%02d", date),
            dateX,
            dateY + paintDate.textSize / 3,
            paintDate
        )
    }

    private fun drawHand(canvas: Canvas, angle: Float, length: Float, paint: Paint) {
        val radians = Math.toRadians(angle.toDouble())

        val startX = centerX
        val startY = centerY
        val endX = centerX + length * sin(radians).toFloat()
        val endY = centerY - length * cos(radians).toFloat()

        canvas.drawLine(startX, startY, endX, endY, paint)
    }
}
