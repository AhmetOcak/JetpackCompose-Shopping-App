package com.ahmetocak.shoppingapp.screens

import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.junit4.ComposeTestRule
import androidx.compose.ui.test.onAllNodesWithTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.Espresso
import com.ahmetocak.shoppingapp.presentation.payment.PaymentTestTags
import com.ahmetocak.shoppingapp.utils.PaymentCard
import com.ahmetocak.shoppingapp.utils.Timeouts
import com.ahmetocak.shoppingapp.utils.waitForNode

class PaymentScreen(private val rule: ComposeTestRule) {

    fun waitUntilShown() = apply {
        rule.waitForNode(hasTestTag(PaymentTestTags.HOLDER_NAME_FIELD))
    }

    fun enterHolderName(name: String) = apply {
        rule.onNodeWithTag(PaymentTestTags.HOLDER_NAME_FIELD).performTextInput(name)
    }

    fun fillCard(card: PaymentCard) = apply {
        enterHolderName(card.holderName)
        rule.onNodeWithTag(PaymentTestTags.CARD_NUMBER_FIELD).performTextInput(card.number)
        rule.onNodeWithTag(PaymentTestTags.EXPIRY_DATE_FIELD).performTextInput(card.expiryDate)
        rule.onNodeWithTag(PaymentTestTags.CVC_FIELD).performTextInput(card.cvc)
    }

    fun tapPay() = apply {
        rule.onNodeWithTag(PaymentTestTags.PAY_BUTTON).performClick()
    }

    fun continueShopping(): HomeScreen {
        rule.onNodeWithTag(PaymentTestTags.CONTINUE_SHOPPING_BUTTON).performClick()
        return HomeScreen(rule).waitUntilShown()
    }

    fun backToCart(): CartScreen {
        Espresso.closeSoftKeyboard()
        Espresso.pressBack()
        return CartScreen(rule)
    }

    fun assertPaymentSucceeded() = apply {
        rule.waitForNode(hasTestTag(PaymentTestTags.SUCCESS_TEXT), Timeouts.PAYMENT)
        rule.onNodeWithTag(PaymentTestTags.SUCCESS_TEXT)
            .assertTextEquals("Payment completed successfully. Thanks for shopping.")
    }

    fun assertStillOnScreen() = apply {
        Espresso.closeSoftKeyboard()
        rule.onNodeWithTag(PaymentTestTags.PAY_BUTTON).assertIsDisplayed()
        rule.onAllNodesWithTag(PaymentTestTags.SUCCESS_TEXT).assertCountEquals(0)
    }
}
