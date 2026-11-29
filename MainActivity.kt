package com.kingaim.pro

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private lateinit var web: WebView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.webChromeClient = WebChromeClient()
        web.webViewClient = WebViewClient()
        web.addJavascriptInterface(AimBridge(), "AimNative")
        setContentView(web)
        web.loadUrl("file:///android_asset/index.html")
    }
    inner class AimBridge {
        @JavascriptInterface fun startOverlay(shape:String, color:String, size:Float, opacity:Float) {
            runOnUiThread {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val i = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName"))
                    startActivity(i)
                } else {
                    val i = Intent(this@MainActivity, CrosshairOverlayService::class.java)
                    i.putExtra("shape", shape); i.putExtra("color", color)
                    i.putExtra("size", size); i.putExtra("opacity", opacity)
                    startService(i)
                }
            }
        }
        @JavascriptInterface fun stopOverlay() {
            runOnUiThread { stopService(Intent(this@MainActivity, CrosshairOverlayService::class.java)) }
        }
        @JavascriptInterface fun hasOverlayPermission(): Boolean = Settings.canDrawOverlays(this@MainActivity)
    }
    override fun onDestroy() { web.destroy(); super.onDestroy() }
}
