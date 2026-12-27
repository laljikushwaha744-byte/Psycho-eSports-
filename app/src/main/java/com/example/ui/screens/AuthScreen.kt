package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.BrandCrest
import com.example.ui.components.LocalBannerImage
import com.example.ui.components.PsychoCard
import com.example.ui.components.PsychoDropdownField
import com.example.ui.components.PsychoPrimaryButton
import com.example.ui.components.PsychoTextField
import com.example.ui.theme.Borderline
import com.example.ui.theme.ObsidianBlack
import com.example.ui.theme.PureWhite
import com.example.ui.theme.ZincDim
import com.example.ui.theme.ZincMuted

@Composable
fun AuthScreen(
    onLogin: () -> Unit,
    onSignUp: (ign: String, uid: String, game: String, role: String) -> Unit
) {
    var isLoginMode by remember { mutableStateOf(true) }

    // Login state
    var loginEmail by remember { mutableStateOf("") }
    var loginPass by remember { mutableStateOf("") }
    var authError by remember { mutableStateOf<String?>(null) }

    // Sign up state
    var suIgn by remember { mutableStateOf("") }
    var suUid by remember { mutableStateOf("") }
    var suEmail by remember { mutableStateOf("") }
    var suGame by remember { mutableStateOf("Free Fire") }
    var suRole by remember { mutableStateOf("Rusher") }
    var suPass by remember { mutableStateOf("") }

    val roles = listOf("IGL", "Rusher", "Sniper", "Supporter", "All Rounder")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBlack)
    ) {
        // Sharp natural mountain night landscape along top edge with crisp fade into solid black
        LocalBannerImage(
            resId = R.drawable.img_natural_hero_1798388544198,
            contentDescription = "Natural night mountain landscape background",
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .align(Alignment.TopCenter)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(214.dp)
                .align(Alignment.TopCenter)
                .background(
                    Brush.verticalGradient(
                        0.0f to Color.Transparent,
                        0.65f to Color.Black.copy(alpha = 0.25f),
                        1.0f to ObsidianBlack
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            PsychoCard(
                modifier = Modifier.widthIn(max = 460.dp),
                contentPadding = 24.dp
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    BrandCrest(size = 58.dp, textSize = 32)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "PSYCHO eSPORTS",
                        style = MaterialTheme.typography.displayMedium,
                        color = PureWhite,
                        letterSpacing = 1.5.sp
                    )
                    Text(
                        text = "COMPETE. DOMINATE. WIN.",
                        style = MaterialTheme.typography.labelSmall,
                        color = ZincMuted,
                        letterSpacing = 2.4.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )

                    Spacer(modifier = Modifier.height(22.dp))

                    // Login / Sign Up segmented toggle
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        color = ObsidianBlack,
                        border = BorderStroke(1.dp, Borderline)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(4.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Surface(
                                onClick = {
                                    isLoginMode = true
                                    authError = null
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("auth_tab_login"),
                                shape = RoundedCornerShape(8.dp),
                                color = if (isLoginMode) PureWhite else Color.Transparent
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "Login",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (isLoginMode) ObsidianBlack else ZincMuted,
                                        fontWeight = if (isLoginMode) FontWeight.Bold else FontWeight.Medium
                                    )
                                }
                            }
                            Surface(
                                onClick = {
                                    isLoginMode = false
                                    authError = null
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("auth_tab_signup"),
                                shape = RoundedCornerShape(8.dp),
                                color = if (!isLoginMode) PureWhite else Color.Transparent
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "Sign Up",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (!isLoginMode) ObsidianBlack else ZincMuted,
                                        fontWeight = if (!isLoginMode) FontWeight.Bold else FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    if (isLoginMode) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            PsychoTextField(
                                value = loginEmail,
                                onValueChange = { loginEmail = it; authError = null },
                                label = "Email or Phone",
                                placeholder = "player@psychoesports.in",
                                modifier = Modifier.testTag("login_email_input"),
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                            )
                            PsychoTextField(
                                value = loginPass,
                                onValueChange = { loginPass = it; authError = null },
                                label = "Password",
                                placeholder = "••••••••",
                                modifier = Modifier.testTag("login_password_input"),
                                visualTransformation = PasswordVisualTransformation()
                            )
                            if (authError != null) {
                                Text(
                                    text = authError.orEmpty(),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            PsychoPrimaryButton(
                                text = "Login to Arena",
                                onClick = {
                                    if (loginEmail.isBlank() || loginPass.isBlank()) {
                                        authError = "Enter your email/phone and password to continue."
                                    } else {
                                        onLogin()
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp)
                                    .testTag("login_submit_button")
                            )
                            Text(
                                text = "Demo: Enter any email & password to enter instantly.",
                                style = MaterialTheme.typography.bodySmall,
                                color = ZincDim,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    } else {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            PsychoTextField(
                                value = suIgn,
                                onValueChange = { suIgn = it; authError = null },
                                label = "In-Game Name (IGN)",
                                placeholder = "e.g. Psycho_Viper",
                                modifier = Modifier.testTag("signup_ign_input")
                            )
                            PsychoTextField(
                                value = suUid,
                                onValueChange = { suUid = it; authError = null },
                                label = "In-Game ID (UID)",
                                placeholder = "e.g. 5182930412",
                                mono = true,
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.testTag("signup_uid_input")
                            )
                            PsychoTextField(
                                value = suEmail,
                                onValueChange = { suEmail = it; authError = null },
                                label = "Email Address",
                                placeholder = "you@example.com",
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                PsychoDropdownField(
                                    label = "Main Game",
                                    selected = suGame,
                                    options = listOf("Free Fire"),
                                    onSelect = { suGame = it },
                                    modifier = Modifier.weight(1f)
                                )
                                PsychoDropdownField(
                                    label = "Role",
                                    selected = suRole,
                                    options = roles,
                                    onSelect = { suRole = it },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            PsychoTextField(
                                value = suPass,
                                onValueChange = { suPass = it; authError = null },
                                label = "Password",
                                placeholder = "Create password",
                                visualTransformation = PasswordVisualTransformation()
                            )
                            if (authError != null) {
                                Text(
                                    text = authError.orEmpty(),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            PsychoPrimaryButton(
                                text = "Create Account",
                                onClick = {
                                    if (suIgn.isBlank() || suUid.isBlank() || suEmail.isBlank() || suPass.isBlank()) {
                                        authError = "Please complete all fields to create your account."
                                    } else {
                                        onSignUp(suIgn, suUid, suGame, suRole)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp)
                                    .testTag("signup_submit_button")
                            )
                        }
                    }
                }
            }
        }
    }
}
