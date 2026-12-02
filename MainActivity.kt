package com.aicoach.freefire

import android.app.Activity
import android.content.Intent
import android.media.projection.MediaProjectionManager
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.view.Gravity

class MainActivity : Activity() {
    private val captureRequest = 4101
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 48, 28, 28)
            setBackgroundColor(Color.rgb(11, 18, 32))
        }
        fun label(text: String, size: Float, color: Int = Color.WHITE): TextView =
            TextView(this).apply { this.text = text; textSize = size; setTextColor(color) }

        root.addView(label("FREE FIRE AI COACH", 25f))
        root.addView(label("LIVE GAMEPLAY ASSISTANT", 13f, Color.rgb(134, 239, 172)))
        root.addView(label("\nStart a coaching session before opening Free Fire. Android will ask you to approve screen sharing.", 16f))
        status = label("\nStatus: Not capturing", 16f, Color.rgb(253, 224, 71))
        root.addView(status)

        val start = Button(this).apply {
            text = "START LIVE CAPTURE"
            setOnClickListener {
                val manager = getSystemService(MEDIA_PROJECTION_SERVICE) as MediaProjectionManager
                startActivityForResult(manager.createScreenCaptureIntent(), captureRequest)
            }
        }
        root.addView(start)
        root.addView(Button(this).apply {
            text = "STOP SESSION"
            setOnClickListener {
                stopService(Intent(this@MainActivity, CaptureService::class.java))
                status.text = "Status: Stopped"
            }
        })
        root.addView(label("\nWHAT THIS BUILD DOES", 18f))
        root.addView(label("• Requests Android screen-capture permission\n• Runs a foreground capture service\n• Reads frames locally for the live-analysis pipeline\n• Does not modify Free Fire or inject game code", 14f))
        root.addView(label("\nAI vision, touch-event analysis, HUD recommendations and voice coaching are the next development stage.", 13f, Color.LTGRAY))
        setContentView(root)
    }

    @Deprecated("Use Activity Result API in production")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == captureRequest && resultCode == RESULT_OK && data != null) {
            val service = Intent(this, CaptureService::class.java).apply {
                putExtra("resultCode", resultCode)
                putExtra("data", data)
            }
            startForegroundService(service)
            status.text = "Status: Live screen capture active"
        } else {
            status.text = "Status: Permission not granted"
        }
    }
}
