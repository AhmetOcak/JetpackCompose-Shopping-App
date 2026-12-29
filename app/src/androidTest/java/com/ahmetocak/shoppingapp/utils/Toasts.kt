package com.ahmetocak.shoppingapp.utils

import android.view.accessibility.AccessibilityEvent
import android.widget.Toast
import androidx.compose.ui.test.ComposeTimeoutException
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.test.platform.app.InstrumentationRegistry
import java.util.concurrent.CopyOnWriteArrayList

fun ComposeTestRule.assertToastShown(
    containing: String,
    timeoutMillis: Long = Timeouts.NETWORK,
    action: () -> Unit
) {
    val uiAutomation = InstrumentationRegistry.getInstrumentation().uiAutomation
    val toastTexts = CopyOnWriteArrayList<String>()
    uiAutomation.setOnAccessibilityEventListener { event ->
        if (event.eventType == AccessibilityEvent.TYPE_NOTIFICATION_STATE_CHANGED &&
            event.className?.toString() == Toast::class.java.name
        ) {
            toastTexts.add(event.text.joinToString())
        }
    }
    try {
        action()
        waitUntil(timeoutMillis) { toastTexts.any { it.contains(containing) } }
    } catch (e: ComposeTimeoutException) {
        throw AssertionError("Toast containing \"$containing\" was not shown. Toasts seen: $toastTexts", e)
    } finally {
        uiAutomation.setOnAccessibilityEventListener(null)
    }
}
