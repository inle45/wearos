package com.example.rolex.wear.complications

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import androidx.wear.watchface.complications.data.ComplicationType
import androidx.wear.watchface.complications.data.ShortTextComplicationData
import androidx.wear.watchface.complications.data.ComplicationData
import androidx.wear.watchface.complications.datasources.ComplicationDataSourceUpdateRequester
import java.util.Calendar

class ComplicationManager(private val context: Context) {

    companion object {
        const val COMPLICATION_ID_DATE = 0
        const val COMPLICATION_ID_BATTERY = 1
        const val COMPLICATION_ID_DAY = 2
        const val COMPLICATION_ID_STEPS = 3
    }

    fun getSupportedComplicationTypes(): Map<Int, IntArray> {
        return mapOf(
            COMPLICATION_ID_DATE to intArrayOf(ComplicationType.SHORT_TEXT),
            COMPLICATION_ID_BATTERY to intArrayOf(ComplicationType.SHORT_TEXT),
            COMPLICATION_ID_DAY to intArrayOf(ComplicationType.SHORT_TEXT),
            COMPLICATION_ID_STEPS to intArrayOf(ComplicationType.SHORT_TEXT)
        )
    }

    fun getDefaultComplicationData(id: Int): ComplicationData {
        return ShortTextComplicationData.Builder(
            text = getPlaceholderText(id),
            contentDescription = getPlaceholderDescription(id)
        ).build()
    }

    private fun getPlaceholderText(id: Int): androidx.wear.watchface.complications.data.PlainComplicationText {
        val text = when (id) {
            COMPLICATION_ID_DATE -> "15"
            COMPLICATION_ID_BATTERY -> "100%"
            COMPLICATION_ID_DAY -> "MON"
            COMPLICATION_ID_STEPS -> "0"
            else -> "--"
        }
        return androidx.wear.watchface.complications.data.PlainComplicationText.Builder(text).build()
    }

    private fun getPlaceholderDescription(id: Int): androidx.wear.watchface.complications.data.ComplicationText {
        val description = when (id) {
            COMPLICATION_ID_DATE -> "Date"
            COMPLICATION_ID_BATTERY -> "Battery"
            COMPLICATION_ID_DAY -> "Day of Week"
            COMPLICATION_ID_STEPS -> "Steps"
            else -> "Complication"
        }
        return androidx.wear.watchface.complications.data.ComplicationText.Builder(description).build()
    }
}
