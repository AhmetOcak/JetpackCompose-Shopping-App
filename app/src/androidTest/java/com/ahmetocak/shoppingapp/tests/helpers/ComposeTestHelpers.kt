package com.ahmetocak.shoppingapp.tests.helpers

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.semantics.getOrNull
import androidx.compose.ui.test.ComposeTimeoutException
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.Espresso
import com.ahmetocak.shoppingapp.presentation.designsystem.components.ProductItemTestTags
import com.ahmetocak.shoppingapp.presentation.home.product.ProductTestTags
import com.ahmetocak.shoppingapp.presentation.login.LoginTestTags
import com.ahmetocak.shoppingapp.presentation.product_detail.ProductDetailTestTags

/*
 * Small reusable steps for tests.
 *
 * They are "extension functions" on ComposeTestRule: in a test you call them
 * like normal methods of the rule, e.g. `composeRule.loginAsTestUser()`.
 */

// ---------------------------------------------------------------------------
// Waiting
// ---------------------------------------------------------------------------

/**
 * Waits until at least one node matching [matcher] is on the screen.
 * If time runs out, the test fails with a readable message (which node we were waiting for).
 *
 * useUnmergedTree = true is needed for texts INSIDE a clickable card:
 * Compose "merges" the content of a clickable element into one node,
 * so the inner Text with its own testTag is only visible in the unmerged tree.
 */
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

/** Opposite of [waitForNode]: waits until no node matches [matcher]. */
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

// ---------------------------------------------------------------------------
// Reading values from the screen
// ---------------------------------------------------------------------------

/**
 * Returns the text shown by a node, e.g. a product title.
 * trim() removes extra "\n" that the product card adds to make titles 2 lines high.
 */
fun SemanticsNodeInteraction.readText(): String {
    val texts = fetchSemanticsNode().config.getOrNull(SemanticsProperties.Text) ?: emptyList()
    return texts.joinToString(" ") { it.text }.trim()
}

/** "$109.95" -> 109.95 */
fun SemanticsNodeInteraction.readPrice(): Double =
    readText().removePrefix("$").replace(',', '.').toDouble()

/** Formats a price exactly like the app does: 109.9 -> "$109.90" */
fun formatPrice(value: Double): String = "$${String.format("%.2f", value)}"

// ---------------------------------------------------------------------------
// Common user flows
// ---------------------------------------------------------------------------

/**
 * Logs in as the test user from [TestData] and waits for the Home screen with products.
 * Precondition: the Login screen is open.
 */
fun ComposeTestRule.loginAsTestUser() {
    waitForNode(hasTestTag(LoginTestTags.LOGIN_BUTTON))

    onNodeWithTag(LoginTestTags.EMAIL_FIELD).performTextInput(TestData.TEST_EMAIL)
    onNodeWithTag(LoginTestTags.PASSWORD_FIELD).performTextInput(TestData.TEST_PASSWORD)
    onNodeWithTag(LoginTestTags.LOGIN_BUTTON).performClick()

    // Home screen is open when its cart icon is visible...
    waitForNode(hasTestTag(ProductTestTags.CART_BUTTON), Timeouts.NETWORK)
    // ...and products are loaded from the internet.
    waitForNode(hasTestTag(ProductItemTestTags.CARD), Timeouts.NETWORK)
}

/**
 * Waits until a login request to Firebase is finished (with success OR error).
 *
 * How it works: after tapping "Login" the form is replaced by a loading spinner,
 * so the Login button disappears. When Firebase answers with an error, the form comes back.
 */
fun ComposeTestRule.waitForLoginRequestToFinish() {
    try {
        waitForNodeToDisappear(hasTestTag(LoginTestTags.LOGIN_BUTTON), timeoutMillis = 3_000)
    } catch (e: AssertionError) {
        // The spinner was shown too briefly for us to notice. This is fine.
    }
    waitForNode(hasTestTag(LoginTestTags.LOGIN_BUTTON), Timeouts.NETWORK)
}

/**
 * On the Home screen opens the product card number [index] (0 = first)
 * and returns the product title shown on the Product screen.
 */
fun ComposeTestRule.openProductFromHome(index: Int): String {
    waitForNode(hasTestTag(ProductItemTestTags.CARD), Timeouts.NETWORK)
    onAllNodesWithTag(ProductItemTestTags.CARD)[index].performClick()

    waitForNode(hasTestTag(ProductDetailTestTags.TITLE))
    return onNodeWithTag(ProductDetailTestTags.TITLE).readText()
}

/**
 * Opens the product number [index] from Home and taps "Add to cart".
 * Stays on the Product screen. Returns the product title.
 */
fun ComposeTestRule.addProductToCartFromHome(index: Int): String {
    val title = openProductFromHome(index)

    onNodeWithTag(ProductDetailTestTags.CART_BUTTON).performClick()
    // The product is saved in the cart when the button text changes.
    waitForNode(hasTestTag(ProductDetailTestTags.CART_BUTTON) and hasText("Go to cart"))

    return title
}

/** Presses the system Back button (like the user does). */
fun pressBack() = Espresso.pressBack()
