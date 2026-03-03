package com.example.githubexplorer.feature.login.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.githubexplorer.feature.login.presentation.model.LoginUiEvent
import com.example.githubexplorer.feature.login.presentation.LoginViewModel
import githubexplorer.composeapp.generated.resources.Res
import githubexplorer.composeapp.generated.resources.emailInputHint
import githubexplorer.composeapp.generated.resources.emailInvalidFormHint
import githubexplorer.composeapp.generated.resources.loginButtonString
import githubexplorer.composeapp.generated.resources.loginWelcomeMsg1
import githubexplorer.composeapp.generated.resources.loginWelcomeMsg2
import githubexplorer.composeapp.generated.resources.passwordInputHint
import githubexplorer.composeapp.generated.resources.passwordRecoveryString
import githubexplorer.composeapp.generated.resources.signUpOffer1
import githubexplorer.composeapp.generated.resources.signUpOffer2
import githubexplorer.composeapp.generated.resources.visibility
import githubexplorer.composeapp.generated.resources.visibilityoff
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    loginViewModel: LoginViewModel = viewModel { LoginViewModel() },
    onNavigateToReposScreen: () -> Unit
){
    val loginUiState = loginViewModel.loginUiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        loginViewModel.events.collect { event ->
            when (event) {
                is LoginUiEvent.LoginSuccessEvent -> onNavigateToReposScreen()
            }
        }
    }

    BoxWithConstraints(
        modifier = modifier
    ) {
        val isLandscape = maxWidth > maxHeight

        Column(
            modifier = Modifier.fillMaxSize()
                .padding(vertical = if (isLandscape) 0.dp else 15.dp, horizontal = if (isLandscape) 50.dp else 15.dp)
        ) {
            Spacer(modifier = Modifier.weight(1f))

            Column(
                modifier = Modifier.weight(3f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            )
            {
                Text(
                    text = stringResource(Res.string.loginWelcomeMsg1),
                    fontWeight = FontWeight.Bold,
                    fontSize = 25.sp,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = stringResource(Res.string.loginWelcomeMsg2),
                    fontWeight = FontWeight.Light,
                    fontSize = 20.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(20.dp))

                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 15.dp)
                        .height(75.dp),
                    value = loginUiState.value.username,
                    onValueChange = { loginViewModel.onUsernameChanged(it) },
                    singleLine = true,
                    placeholder = {
                        Text(
                            text = stringResource(Res.string.emailInputHint),
                            color = Color.Gray,
                            fontSize = 14.sp
                        )
                    },
                    isError = (loginUiState.value.error),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = Color.Gray,
                        unfocusedContainerColor = Color.Transparent,
                        focusedContainerColor = Color.Transparent,
                        errorContainerColor = MaterialTheme.colorScheme.errorContainer,
                        errorBorderColor = MaterialTheme.colorScheme.error,
                        errorLabelColor = MaterialTheme.colorScheme.error
                    ),
                    supportingText = {
                        if (loginUiState.value.error) {
                            Text(
                                text = stringResource(Res.string.emailInvalidFormHint),
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                TextField(
                    value = loginUiState.value.password,
                    onValueChange = { loginViewModel.onPasswordChanged(it) },
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 15.dp),
                    visualTransformation = if (loginUiState.value.isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    singleLine = true,
                    placeholder = {
                        Text(
                            text = stringResource(Res.string.passwordInputHint),
                            color = Color.Gray,
                            fontSize = 14.sp
                        )
                    },
                    trailingIcon = {
                        IconButton(
                            onClick = { loginViewModel.onPasswordVisibilityChanged() }
                        ) {
                            Icon(
                                painter = if (loginUiState.value.isPasswordVisible) painterResource(Res.drawable.visibility) else painterResource(
                                    Res.drawable.visibilityoff
                                ),
                                contentDescription = "Show/hide password button"
                            )
                        }
                    }
                )

                Spacer(modifier = Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    horizontalArrangement = Arrangement.End
                ) {
                    TextButton(
                        onClick = { },
                    ) {
                        Text(
                            text = stringResource(Res.string.passwordRecoveryString),
                            color = Color.Black
                        )
                    }
                }

                Button(
                    onClick = { loginViewModel.onLoginButtonClick() },
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 15.dp)
                        .height(50.dp),
                    enabled = loginUiState.value.isLoginButtonActive,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonColors(
                        contentColor = Color.White,
                        containerColor = Color(0xFF018786),
                        disabledContainerColor = Color(0xFF708090),
                        disabledContentColor = Color.White
                    )
                ) {
                    Text(
                        text = stringResource(Res.string.loginButtonString),
                        fontSize = 18.sp
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth()
                        .padding(horizontal = 10.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(
                        onClick = {  },
                    ) {
                        Text(text = stringResource(Res.string.signUpOffer1), color = Color.Black)
                        Text(
                            text = stringResource(Res.string.signUpOffer2),
                            color = Color(0xFF018786)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun LoginScreenPreview(){
    MaterialTheme{
        LoginScreen(onNavigateToReposScreen = { })
    }
}