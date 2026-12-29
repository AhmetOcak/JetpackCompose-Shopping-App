package com.ahmetocak.shoppingapp.tests

import android.Manifest
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.rule.GrantPermissionRule
import com.ahmetocak.shoppingapp.presentation.MainActivity
import com.ahmetocak.shoppingapp.presentation.cart.CartItemTestTags
import com.ahmetocak.shoppingapp.presentation.cart.CartTestTags
import com.ahmetocak.shoppingapp.presentation.home.product.ProductTestTags
import com.ahmetocak.shoppingapp.presentation.payment.PaymentTestTags
import com.ahmetocak.shoppingapp.presentation.product_detail.ProductDetailTestTags
import com.ahmetocak.shoppingapp.tests.helpers.CleanAppStateRule
import com.ahmetocak.shoppingapp.tests.helpers.Timeouts
import com.ahmetocak.shoppingapp.tests.helpers.addProductToCartFromHome
import com.ahmetocak.shoppingapp.tests.helpers.formatPrice
import com.ahmetocak.shoppingapp.tests.helpers.loginAsTestUser
import com.ahmetocak.shoppingapp.tests.helpers.pressBack
import com.ahmetocak.shoppingapp.tests.helpers.readPrice
import com.ahmetocak.shoppingapp.tests.helpers.readText
import com.ahmetocak.shoppingapp.tests.helpers.waitForNode
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/** TC-04 (buy a product) and TC-05 (change quantity / remove in cart). */
@RunWith(AndroidJUnit4::class)
class CartTest {

    @get:Rule(order = 0)
    val permissionRule: GrantPermissionRule =
        GrantPermissionRule.grant(Manifest.permission.POST_NOTIFICATIONS)

    @get:Rule(order = 1)
    val cleanStateRule = CleanAppStateRule() // cart is empty at start

    @get:Rule(order = 2)
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun tc04_buyProduct_paymentSucceedsAndCartIsEmpty() {
        composeRule.loginAsTestUser()

        // 1-2. Open a product and add it to the cart
        val productTitle = composeRule.addProductToCartFromHome(index = 0)

        // 3. The same button now says "Go to cart" -> opens the Cart
        composeRule.onNodeWithTag(ProductDetailTestTags.CART_BUTTON).performClick()
        composeRule.waitForNode(hasTestTag(CartItemTestTags.ITEM))
        composeRule.onAllNodesWithTag(CartItemTestTags.ITEM).assertCountEquals(1)
        composeRule.onNodeWithTag(CartItemTestTags.TITLE).assertTextEquals(productTitle)

        // 4. Checkout -> Payment screen
        composeRule.onNodeWithTag(CartTestTags.CHECKOUT_BUTTON).performClick()
        composeRule.waitForNode(hasTestTag(PaymentTestTags.HOLDER_NAME_FIELD))

        // 5. All 4 fields are required. Expiry date is 4 digits without "/" (MMYY).
        composeRule.onNodeWithTag(PaymentTestTags.HOLDER_NAME_FIELD).performTextInput("Test User")
        composeRule.onNodeWithTag(PaymentTestTags.CARD_NUMBER_FIELD).performTextInput("4242424242424242")
        composeRule.onNodeWithTag(PaymentTestTags.EXPIRY_DATE_FIELD).performTextInput("1230")
        composeRule.onNodeWithTag(PaymentTestTags.CVC_FIELD).performTextInput("123")

        // 6. Pay. The app "processes" the payment for 4 seconds.
        composeRule.onNodeWithTag(PaymentTestTags.PAY_BUTTON).performClick()
        composeRule.waitForNode(hasTestTag(PaymentTestTags.SUCCESS_TEXT), Timeouts.PAYMENT)
        composeRule.onNodeWithTag(PaymentTestTags.SUCCESS_TEXT)
            .assertTextEquals("Payment completed successfully. Thanks for shopping.")

        // After "Continue shopping" we are on Home; the cart must be empty now.
        composeRule.onNodeWithTag(PaymentTestTags.CONTINUE_SHOPPING_BUTTON).performClick()
        composeRule.waitForNode(hasTestTag(ProductTestTags.CART_BUTTON))
        composeRule.onNodeWithTag(ProductTestTags.CART_BUTTON).performClick()
        composeRule.waitForNode(hasTestTag(CartTestTags.EMPTY_VIEW))
        composeRule.onAllNodesWithTag(CartItemTestTags.ITEM).assertCountEquals(0)
    }

    @Test
    fun tc05_changeQuantityAndRemoveProduct_totalIsRecalculated() {
        composeRule.loginAsTestUser()

        // Precondition: two different products in the cart, quantity 1 each.
        val firstTitle = composeRule.addProductToCartFromHome(index = 0)
        pressBack()
        val secondTitle = composeRule.addProductToCartFromHome(index = 1)
        pressBack()

        // 1. Open the cart
        composeRule.onNodeWithTag(ProductTestTags.CART_BUTTON).performClick()
        composeRule.waitForNode(hasTestTag(CartItemTestTags.ITEM))
        composeRule.onAllNodesWithTag(CartItemTestTags.ITEM).assertCountEquals(2)

        // Remember the price of one piece of the first product.
        val firstUnitPrice = composeRule
            .onAllNodesWithTag(CartItemTestTags.PRICE)[cartRowOf(firstTitle)]
            .readPrice()

        // 2. Increase quantity of the first product to 2
        composeRule.onAllNodesWithTag(CartItemTestTags.INCREASE_BUTTON)[cartRowOf(firstTitle)]
            .performClick()
        composeRule.onAllNodesWithTag(CartItemTestTags.COUNT)[cartRowOf(firstTitle)]
            .assertTextEquals("2")

        // 3. Remove the second product
        composeRule.onAllNodesWithTag(CartItemTestTags.REMOVE_BUTTON)[cartRowOf(secondTitle)]
            .performClick()

        // Expected: only the first product left, quantity 2, totals = 2 x price.
        val expectedTotal = formatPrice(firstUnitPrice * 2)

        composeRule.waitForNode(hasTestTag(CartTestTags.SUBTOTAL) and hasText(expectedTotal))
        // KNOWN APP BUG (found by this test): the subtotal is already recalculated and the item
        // is deleted from the database, but the removed row stays visible in the list
        // until the Cart screen is reopened. So this check currently FAILS.
        composeRule.onAllNodesWithTag(CartItemTestTags.ITEM).assertCountEquals(1)
        composeRule.onAllNodesWithText(secondTitle).assertCountEquals(0)
        composeRule.onNodeWithTag(CartItemTestTags.TITLE).assertTextEquals(firstTitle)
        composeRule.onNodeWithTag(CartItemTestTags.COUNT).assertTextEquals("2")
        composeRule.onNodeWithTag(CartItemTestTags.PRICE).assertTextEquals(expectedTotal)
        composeRule.onNodeWithTag(CartTestTags.SUBTOTAL).assertIsDisplayed()
    }

    /**
     * Finds the row number (0, 1, ...) of the product with [title] in the cart.
     * We search by title instead of assuming "first row = first added product",
     * because the order of rows is decided by the database.
     */
    private fun cartRowOf(title: String): Int {
        val titles = composeRule.onAllNodesWithTag(CartItemTestTags.TITLE)
            .fetchSemanticsNodes()
            .indices
            .map { index -> composeRule.onAllNodesWithTag(CartItemTestTags.TITLE)[index].readText() }
        val row = titles.indexOf(title)
        assertTrue("Product '$title' not found in the cart. Cart has: $titles", row >= 0)
        return row
    }
}
