package com.example.rolex.wear.watchface

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.Canvas
import android.graphics.SurfaceTexture
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.view.SurfaceHolder
import androidx.wear.watchface.CanvasWatchFaceService
import androidx.wear.watchface.WatchFaceService
import androidx.wear.watchface.WatchState
import com.example.rolex.wear.config.WatchFaceConfig
import com.example.rolex.wear.rendering.RolexWatchFaceRenderer
import com.example.rolex.wear.complications.ComplicationManager
import java.util.Calendar
import java.util.TimeZone

class RolexWatchFaceService : CanvasWatchFaceService() {

    override fun onCreateEngine(): Engine = RolexEngine()

    private inner class RolexEngine : CanvasWatchFaceService.Engine() {
        private val renderer = RolexWatchFaceRenderer()
        private val complicationManager = ComplicationManager(this@RolexWatchFaceService)
        private val calendar = Calendar.getInstance()
        private val handler = Handler(Looper.getMainLooper())
        private var isAmbientMode = false
        private var isLowBitAmbient = false
        private var isBurnInProtectionMode = false

        private val tickReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context?, intent: Intent?) {
                invalidate()
            }
        }

        override fun onCreate(surfaceHolder: SurfaceHolder) {
            super.onCreate(surfaceHolder)
            setupComplicationData()
        }

        override fun onSurfaceChanged(holder: SurfaceHolder, format: Int, width: Int, height: Int) {
            super.onSurfaceChanged(holder, format, width, height)
            renderer.onSurfaceChanged(width, height)
        }

        override fun onDraw(canvas: Canvas, bounds: android.graphics.Rect) {
            calendar.timeInMillis = System.currentTimeMillis()
            renderer.draw(canvas, calendar, isAmbientMode)
        }

        override fun onTimeTick() {
            super.onTimeTick()
            invalidate()
        }

        override fun onAmbientModeChanged(inAmbientMode: Boolean) {
            super.onAmbientModeChanged(inAmbientMode)
            isAmbientMode = inAmbientMode
            invalidate()
        }

        override fun onLowBitAmbientModeChanged(inLowBitAmbientMode: Boolean) {
            super.onLowBitAmbientModeChanged(inLowBitAmbientMode)
            isLowBitAmbient = inLowBitAmbientMode
            invalidate()
        }

        override fun onBurnInProtectionModeChanged(inBurnInProtectionMode: Boolean) {
            super.onBurnInProtectionModeChanged(inBurnInProtectionMode)
            isBurnInProtectionMode = inBurnInProtectionMode
            invalidate()
        }

        override fun onVisibilityChanged(visible: Boolean) {
            super.onVisibilityChanged(visible)

            if (visible) {
                registerReceiver()
                invalidate()
            } else {
                unregisterReceiver()
            }
        }

        private fun registerReceiver() {
            val filter = IntentFilter(Intent.ACTION_TIME_TICK)
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    this@RolexWatchFaceService.registerReceiver(tickReceiver, filter, Context.RECEIVER_EXPORTED)
                } else {
                    this@RolexWatchFaceService.registerReceiver(tickReceiver, filter)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        private fun unregisterReceiver() {
            try {
                this@RolexWatchFaceService.unregisterReceiver(tickReceiver)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        private fun setupComplicationData() {
            for ((id, types) in complicationManager.getSupportedComplicationTypes()) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    try {
                        val defaultData = complicationManager.getDefaultComplicationData(id)
                        // Set default complication data
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            }
        }
    }
}
