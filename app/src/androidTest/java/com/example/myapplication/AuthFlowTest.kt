
package com.example.myapplication

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.firebase.auth.FirebaseAuth
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AuthFlowTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        // Ensure we have a clean slate before each test
        FirebaseAuth.getInstance().signOut()
    }

    @Test
    fun when_not_logged_in_login_screen_is_shown() {
        // Wait for the UI to settle
        composeTestRule.waitForIdle()
        // Check if the "Login" screen is displayed by looking for its title
        composeTestRule.onNodeWithText("Login").assertIsDisplayed()
    }
}
