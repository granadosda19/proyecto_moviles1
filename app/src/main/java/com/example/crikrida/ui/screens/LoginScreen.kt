package com.example.crikrida.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

import com.example.crikrida.R
import com.example.crikrida.data.repository.UserRepository
import com.example.crikrida.ui.components.BrandMark
import com.example.crikrida.ui.components.GradientButton
import com.example.crikrida.ui.components.TechBackground
import com.example.crikrida.ui.components.techFieldColors
import com.example.crikrida.ui.theme.BorderGradient
import com.example.crikrida.ui.theme.BrandGradient
import com.example.crikrida.ui.theme.CriKriDaTheme
import com.example.crikrida.ui.theme.Cyan
import com.example.crikrida.ui.theme.Panel
import com.example.crikrida.ui.theme.TextMuted
import com.example.crikrida.ui.theme.TextPrimary
import com.example.crikrida.ui.viewmodel.LoginAuthenticationError
import com.example.crikrida.ui.viewmodel.LoginUiState
import com.example.crikrida.ui.viewmodel.LoginValidationError
import com.example.crikrida.ui.viewmodel.LoginViewModel
import com.example.crikrida.ui.viewmodel.LoginViewModelFactory

@Composable
fun LoginRoute(
    modifier: Modifier = Modifier,
    userRepository: UserRepository,
    onLoginSuccess: () -> Unit = {}
){
    val viewModel: LoginViewModel = viewModel(factory = LoginViewModelFactory(userRepository))
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(uiState.isAuthenticated) {
        if (uiState.isAuthenticated) {
            onLoginSuccess()
            viewModel.resetState()
        }
    }

    LoginScreen(
        modifier = modifier,
        uiState = uiState,
        onEmailChange = {
            viewModel.onEmailChange(it)
        },
        onPasswordChange = {
            viewModel.onPasswordChange(it)
        },
        onLoginClick = {
            viewModel.validateInput()
        }
    )
}

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    uiState: LoginUiState = LoginUiState(),
    onEmailChange: (String) -> Unit = {},
    onPasswordChange: (String) -> Unit = {},
    onLoginClick: () -> Unit = {}
) {
    var passwordVisible by remember { mutableStateOf(false) }

    val validationMessage = when (uiState.validationError) {
        LoginValidationError.EMAIL_REQUIRED ->
            stringResource(R.string.login_username_required)

        LoginValidationError.PASSWORD_REQUIRED ->
            stringResource(R.string.login_password_required)

        null -> null
    }

    TechBackground(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .systemBarsPadding()
                .imePadding(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp, vertical = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                BrandMark(size = 76.dp)

                Spacer(modifier = Modifier.height(18.dp))

                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        brush = BrandGradient
                    )
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = stringResource(R.string.brand_tagline).uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(32.dp))

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Panel.copy(alpha = 0.88f)
                    ),
                    border = BorderStroke(1.dp, BorderGradient)
                ) {

                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = stringResource(R.string.login_card_title),
                                style = MaterialTheme.typography.headlineSmall,
                                color = TextPrimary
                            )

                            Text(
                                text = stringResource(R.string.login_subtitle),
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextMuted
                            )
                        }

                        OutlinedTextField(
                            value = uiState.email,
                            onValueChange = onEmailChange,
                            label = {
                                Text(
                                    text = stringResource(
                                        R.string.login_username_label
                                    )
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Email,
                                    contentDescription = null
                                )
                            },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Email
                            ),
                            colors = techFieldColors(),
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp)
                        )

                        OutlinedTextField(
                            value = uiState.password,
                            onValueChange = onPasswordChange,
                            label = {
                                Text(
                                    text = stringResource(
                                        R.string.login_password_label
                                    )
                                )
                            },
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = null
                                )
                            },
                            trailingIcon = {
                                TextButton(
                                    onClick = { passwordVisible = !passwordVisible }
                                ) {
                                    Text(
                                        text = if (passwordVisible) {
                                            stringResource(R.string.login_hide_password)
                                        } else {
                                            stringResource(R.string.login_show_password)
                                        },
                                        color = Cyan,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                            },
                            visualTransformation = if (passwordVisible) {
                                VisualTransformation.None
                            } else {
                                PasswordVisualTransformation()
                            },
                            keyboardOptions = KeyboardOptions(
                                keyboardType = KeyboardType.Password
                            ),
                            colors = techFieldColors(),
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            shape = RoundedCornerShape(14.dp)
                        )

                        if (
                            uiState.authenticationError ==
                            LoginAuthenticationError.INVALID_CREDENTIALS
                        ) {
                            Text(
                                text = stringResource(
                                    R.string.login_invalid_credentials
                                ),
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        if (validationMessage != null) {
                            Text(
                                text = validationMessage,
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }

                        GradientButton(
                            text = stringResource(R.string.login_button),
                            onClick = onLoginClick,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = stringResource(R.string.login_footer),
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {

    CriKriDaTheme {
        LoginScreen()
    }
}
