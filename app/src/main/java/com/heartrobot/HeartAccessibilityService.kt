package com.heartrobot

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo

class HeartAccessibilityService : AccessibilityService() {

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event?.eventType != AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED) return

        val root = rootInActiveWindow ?: return
        clickHeart(root)
    }

    private fun clickHeart(node: AccessibilityNodeInfo) {
        if (node.isClickable && node.contentDescription?.toString()?.contains("like", true) == true) {
            node.performAction(AccessibilityNodeInfo.ACTION_CLICK)
        }

        for (i in 0 until node.childCount) {
            node.getChild(i)?.let { clickHeart(it) }
        }
    }

    override fun onInterrupt() {}
}
