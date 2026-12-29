package com.ahmetocak.shoppingapp.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ahmetocak.shoppingapp.base.BaseTest
import com.ahmetocak.shoppingapp.utils.TestData
import com.ahmetocak.shoppingapp.utils.assertToastShown
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginTest : BaseTest() {

    @Test
    fun tc01_loginWithValidCredentials_opensHome() {
        loginScreen
            .loginAs(TestData.testEmail, TestData.testPassword)
            .assertTitleShown()
    }

    @Test
    fun tc07_loginWithInvalidEmailFormat_showsEmailError() {
        loginScreen
            .waitUntilShown()
            .enterEmail(TestData.INVALID_EMAIL)
            .enterPassword(TestData.VALID_NEW_PASSWORD)
            .tapLogin()
            .assertErrorShown("Please enter a valid email")
            .assertIsDisplayed()
    }

    @Test
    fun tc08_loginWithWrongPassword_staysOnLoginScreen() {
        loginScreen
            .waitUntilShown()
            .enterEmail(TestData.testEmail)
            .enterPassword(TestData.WRONG_PASSWORD)

        composeRule.assertToastShown(containing = "credential is incorrect") {
            loginScreen.tapLogin()
        }

        loginScreen
            .waitForLoginRequestToFinish()
            .assertIsDisplayed()
    }

    @Test
    fun tc09_loginWithNotRegisteredEmail_staysOnLoginScreen() {
        loginScreen
            .waitUntilShown()
            .enterEmail(TestData.uniqueEmail(prefix = "not_registered"))
            .enterPassword(TestData.VALID_NEW_PASSWORD)
            .tapLogin()
            .waitForLoginRequestToFinish()
            .assertIsDisplayed()
    }

    @Test
    fun tc10_loginWithEmptyFields_showsErrorsForBothFields() {
        loginScreen
            .waitUntilShown()
            .assertLoginButtonEnabled()
            .tapLogin()
            .assertErrorCount("Please fill in this field", 2)
            .assertIsDisplayed()
    }
}
