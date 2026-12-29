package com.ahmetocak.shoppingapp.tests

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ahmetocak.shoppingapp.domain.repository.FirebaseRepository
import com.ahmetocak.shoppingapp.presentation.designsystem.theme.ShoppingAppTheme
import com.ahmetocak.shoppingapp.presentation.login.LoginViewModel
import com.ahmetocak.shoppingapp.screens.LoginScreen
import com.ahmetocak.shoppingapp.utils.Timeouts
import com.google.android.gms.tasks.Tasks
import com.google.firebase.auth.AuthResult
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.Dispatchers
import org.junit.Assert.assertFalse
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import com.ahmetocak.shoppingapp.presentation.login.LoginScreen as LoginScreenContent

@RunWith(AndroidJUnit4::class)
class LoginIsolatedTest {

    @get:Rule
    val composeRule = createComposeRule()

    private val repository: FirebaseRepository = mockk()
    private val loginScreen = LoginScreen(composeRule)

    @Volatile
    private var loggedIn = false

    @Test
    fun login_withValidCredentials_navigatesAway() {
        every { repository.login(any()) } returns Tasks.forResult(mockk<AuthResult>())
        showLoginScreen()

        loginScreen
            .enterEmail("test@example.com")
            .enterPassword("qwerty123")
            .tapLogin()

        composeRule.waitUntil(Timeouts.UI) { loggedIn }
        verify(exactly = 1) { repository.login(any()) }
    }

    @Test
    fun login_withWrongPassword_staysOnLoginScreen() {
        every { repository.login(any()) } returns Tasks.forException(Exception("The password is invalid"))
        showLoginScreen()

        loginScreen
            .enterEmail("test@example.com")
            .enterPassword("wrongpass")
            .tapLogin()
            .assertIsDisplayed()

        verify(exactly = 1) { repository.login(any()) }
        assertFalse(loggedIn)
    }

    @Test
    fun login_withEmptyFields_showsTwoValidationErrors() {
        showLoginScreen()

        loginScreen
            .tapLogin()
            .assertErrorCount("Please fill in this field", 2)

        verify(exactly = 0) { repository.login(any()) }
    }

    private fun showLoginScreen() {
        val viewModel = LoginViewModel(
            firebaseRepository = repository,
            ioDispatcher = Dispatchers.Unconfined,
            preferenceManager = mockk(relaxed = true)
        )
        composeRule.setContent {
            ShoppingAppTheme {
                LoginScreenContent(
                    onSignUpClick = {},
                    onLoginClick = { loggedIn = true },
                    viewModel = viewModel
                )
            }
        }
    }
}
