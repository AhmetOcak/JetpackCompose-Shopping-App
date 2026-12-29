package com.ahmetocak.shoppingapp.screens

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.ahmetocak.shoppingapp.presentation.cart.CartItemTestTags
import com.ahmetocak.shoppingapp.presentation.cart.CartTestTags
import com.ahmetocak.shoppingapp.utils.readTexts
import com.ahmetocak.shoppingapp.utils.waitForNode
import com.ahmetocak.shoppingapp.utils.waitForNodeCount
import org.junit.Assert.assertTrue

class CartScreen(private val rule: ComposeTestRule) {

    fun assertItemCount(count: Int) = apply {
        rule.waitForNodeCount(hasTestTag(CartItemTestTags.ITEM), count)
        rule.onAllNodesWithTag(CartItemTestTags.ITEM).assertCountEquals(count)
    }

    fun assertContains(title: String) = apply {
        rule.waitForNode(hasTestTag(CartItemTestTags.TITLE) and hasText(title))
    }

    fun assertQuantity(title: String, quantity: Int) = apply {
        rule.onAllNodesWithTag(CartItemTestTags.COUNT)[rowOf(title)].assertTextEquals(quantity.toString())
    }

    fun assertIsEmpty() = apply {
        rule.waitForNode(hasTestTag(CartTestTags.EMPTY_VIEW))
        rule.onAllNodesWithTag(CartItemTestTags.ITEM).assertCountEquals(0)
    }

    fun assertCheckoutNotAvailable() = apply {
        rule.onAllNodesWithTag(CartTestTags.CHECKOUT_BUTTON).assertCountEquals(0)
    }

    fun tapCheckout(): PaymentScreen {
        rule.waitForNode(hasTestTag(CartTestTags.CHECKOUT_BUTTON))
        rule.onNodeWithTag(CartTestTags.CHECKOUT_BUTTON).performClick()
        return PaymentScreen(rule).waitUntilShown()
    }

    private fun rowOf(title: String): Int {
        val titles = rule.onAllNodesWithTag(CartItemTestTags.TITLE).readTexts()
        val row = titles.indexOf(title)
        assertTrue("Product '$title' not found in the cart. Cart has: $titles", row >= 0)
        return row
    }
}
