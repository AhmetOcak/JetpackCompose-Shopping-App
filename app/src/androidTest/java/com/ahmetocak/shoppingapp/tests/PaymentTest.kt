package com.ahmetocak.shoppingapp.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ahmetocak.shoppingapp.base.BaseTest
import com.ahmetocak.shoppingapp.utils.LoggedInWithCartRule
import com.ahmetocak.shoppingapp.utils.TestData
import com.ahmetocak.shoppingapp.utils.Timeouts
import org.junit.Test
import org.junit.rules.TestRule
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PaymentTest : BaseTest() {

    override val preparedState: TestRule = LoggedInWithCartRule(listOf(TestData.cartProduct))

    @Test
    fun tc04_preparedState_paymentSucceedsAndCartIsEmpty() {
        homeScreen
            .waitUntilShown(Timeouts.NETWORK)
            .openCart()
            .assertItemCount(1)
            .assertContains(TestData.cartProduct.title)
            .tapCheckout()
            .fillCard(TestData.validCard)
            .tapPay()
            .assertPaymentSucceeded()
            .continueShopping()
            .openCart()
            .assertIsEmpty()
    }
}
