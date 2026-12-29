package com.ahmetocak.shoppingapp.utils

import androidx.compose.ui.test.ComposeTimeoutException
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.junit4.ComposeTestRule

fun ComposeTestRule.waitForNode(
    matcher: SemanticsMatcher,
    timeoutMillis: Long = Timeouts.UI,
    useUnmergedTree: Boolean = false
) {
    try {
        waitUntil(timeoutMillis) {
            onAllNodes(matcher, useUnmergedTree).fetchSemanticsNodes().isNotEmpty()
        }
    } catch (e: ComposeTimeoutException) {
        throw AssertionError("Waited $timeoutMillis ms, but no node appeared: ${matcher.description}", e)
    }
}

fun ComposeTestRule.waitForNodeToDisappear(
    matcher: SemanticsMatcher,
    timeoutMillis: Long = Timeouts.UI
) {
    try {
        waitUntil(timeoutMillis) {
            onAllNodes(matcher).fetchSemanticsNodes().isEmpty()
        }
    } catch (e: ComposeTimeoutException) {
        throw AssertionError("Waited $timeoutMillis ms, but node is still there: ${matcher.description}", e)
    }
}

fun ComposeTestRule.waitForNodeCount(
    matcher: SemanticsMatcher,
    count: Int,
    timeoutMillis: Long = Timeouts.UI
) {
    try {
        waitUntil(timeoutMillis) {
            onAllNodes(matcher).fetchSemanticsNodes().size == count
        }
    } catch (e: ComposeTimeoutException) {
        val actual = onAllNodes(matcher).fetchSemanticsNodes().size
        throw AssertionError("Expected $count nodes (${matcher.description}), but found $actual", e)
    }
}
