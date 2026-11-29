package com.kingaim.pro

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.os.IBinder
import android.view.Gravity
import android.view.WindowManager
import android.widget.TextView

class CrosshairOverlayService : Service() {
    private var wm: WindowManager? = null
    private var view: TextView? = null
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        remove()
        val shape = intent?.getStringExtra("shape") ?: "＋"
        val color = try { Color.parseColor(intent?.getStringExtra("color") ?: "#39FF14") } catch (_: Exception) { Color.GREEN }
        val size = intent?.getFloatExtra("size", 34f) ?: 34f
        val alpha = intent?.getFloatExtra("opacity", 1f) ?: 1f
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        view = TextView(this).apply {
            text = shape; textSize = size; typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.argb((alpha.coerceIn(.1f,1f)*255).toInt(), Color.red(color), Color.green(color), Color.blue(color)))
            gravity = Gravity.CENTER
        }
        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT, WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
            PixelFormat.TRANSLUCENT
        ).apply { gravity = Gravity.CENTER }
        wm?.addView(view, params)
        return START_NOT_STICKY
    }
    private fun remove() { try { view?.let { wm?.removeView(it) } } catch (_: Exception) {}; view = null }
    override fun onDestroy() { remove(); super.onDestroy() }
    override fun onBind(intent: Intent?): IBinder? = null
}
