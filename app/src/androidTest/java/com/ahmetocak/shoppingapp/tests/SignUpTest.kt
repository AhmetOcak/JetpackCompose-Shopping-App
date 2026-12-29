package com.ahmetocak.shoppingapp.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ahmetocak.shoppingapp.base.BaseTest
import com.ahmetocak.shoppingapp.utils.TestData
import com.ahmetocak.shoppingapp.utils.Timeouts
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SignUpTest : BaseTest() {

    @Test
    fun tc02_signUpWithNewUser_returnsToLoginScreen() {
        val signUpScreen = loginScreen
            .openSignUp()
            .fillForm(TestData.uniqueEmail(), TestData.VALID_NEW_PASSWORD)
            .tapSignUp()

        loginScreen.waitUntilShown(Timeouts.NETWORK)
        signUpScreen.assertIsClosed()
    }

    @Test
    fun tc11_signUpWithInvalidEmailFormat_showsEmailError() {
        loginScreen
            .openSignUp()
            .fillForm(TestData.INVALID_EMAIL, TestData.VALID_NEW_PASSWORD)
            .tapSignUp()
            .assertErrorShown("Please enter a valid email")
            .assertIsDisplayed()
    }
}
