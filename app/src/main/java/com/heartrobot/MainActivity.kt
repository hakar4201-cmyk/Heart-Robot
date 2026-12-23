package com.heartrobot

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.accessibilityservice.AccessibilityServiceInfo
import android.view.accessibility.AccessibilityManager
import android.content.Context

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 60, 30, 30)

        val title = TextView(this)
        title.text = "❤️ HEART ROBOT"
        title.textSize = 28f
        layout.addView(title)

        val start = Button(this)
        start.text = "START"
        start.setOnClickListener {
            val manager = getSystemService(Context.ACCESSIBILITY_SERVICE) as AccessibilityManager
            val enabled = manager.getEnabledAccessibilityServiceList(AccessibilityServiceInfo.FEEDBACK_ALL_MASK)
                .any { it.resolveInfo.serviceInfo.name == HeartAccessibilityService::class.java.name }

            if (enabled) {
                title.text = "❤️ ROBOT IS ON"
            } else {
                startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
            }
        }
        layout.addView(start)

        setContentView(layout)
    }
}
