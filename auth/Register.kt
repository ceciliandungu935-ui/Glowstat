package com.beauty.glowstat.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.beauty.glowstat.R
import com.beauty.glowstat.data.AuthViewModel
import com.beauty.glowstat.ui.theme.GlowStatTheme
import kotlinx.coroutines.launch

// GlowStat colour palette
private val GlowCream = Color(0xFFFFF5EF)
private val GlowPink = Color(0xFFF5C9CE)
private val GlowBrown = Color(0xFF603626)
private val GlowRose = Color(0xFFC98289)
private val GlowWhite = Color(0xFFFFFBF8)

@Composable
fun RegisterScreen(navController: NavController) {

    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    val authViewModel = remember(navController, context) {
        AuthViewModel(navController = navController, context = context)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GlowCream)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 25.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(15.dp))

        // Hero image
        Image(
            painter = painterResource(id = R.drawable.theglowstatmodel),
            contentDescription = "GlowStat welcome image",
            modifier = Modifier.size(155.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Heading
        Text(
            text = "Create your account ♡",
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold,
            color = GlowBrown,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Join us and start your beauty journey",
            fontSize = 14.sp,
            color = GlowBrown.copy(alpha = 0.75f),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(28.dp))

        // Username
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            leadingIcon = {
                Icon(Icons.Default.Person, contentDescription = null)
            },
            label = { Text("Username") },
            shape = RoundedCornerShape(15.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text
            ),
            colors = glowTextFieldColors()
        )

        Spacer(modifier = Modifier.height(15.dp))

        // Email
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            leadingIcon = {
                Icon(Icons.Default.Email, contentDescription = null)
            },
            label = { Text("Email address") },
            shape = RoundedCornerShape(15.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            ),
            colors = glowTextFieldColors()
        )

        Spacer(modifier = Modifier.height(15.dp))

        // Password
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            leadingIcon = {
                Icon(Icons.Default.Lock, contentDescription = null)
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        passwordVisible = !passwordVisible
                    }
                ) {
                    Text(
                        text = if (passwordVisible) "Hide" else "Show",
                        color = GlowBrown,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            label = { Text("Password") },
            shape = RoundedCornerShape(15.dp),
            visualTransformation = if (passwordVisible)
                VisualTransformation.None
            else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            colors = glowTextFieldColors()
        )

        Spacer(modifier = Modifier.height(15.dp))

        // Confirm password
        OutlinedTextField(
            value = confirmPassword,
            onValueChange = { confirmPassword = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            leadingIcon = {
                Icon(Icons.Default.Done, contentDescription = null)
            },
            trailingIcon = {
                IconButton(
                    onClick = {
                        confirmPasswordVisible = !confirmPasswordVisible
                    }
                ) {
                    Text(
                        text = if (confirmPasswordVisible) "Hide" else "Show",
                        color = GlowBrown,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            label = { Text("Confirm password") },
            shape = RoundedCornerShape(15.dp),
            visualTransformation = if (confirmPasswordVisible)
                VisualTransformation.None
            else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            colors = glowTextFieldColors()
        )

        Spacer(modifier = Modifier.height(25.dp))

        // Register button
        Button(
            onClick = {
                when {
                    username.isBlank() ||
                            email.isBlank() ||
                            password.isBlank() ||
                            confirmPassword.isBlank() -> {
                        android.widget.Toast.makeText(
                            context,
                            "Please fill in all fields",
                            android.widget.Toast.LENGTH_SHORT
                        ).show()
                    }

                    password != confirmPassword -> {
                        android.widget.Toast.makeText(
                            context,
                            "Passwords do not match",
                            android.widget.Toast.LENGTH_SHORT
                        ).show()
                    }

                    password.length < 6 -> {
                        android.widget.Toast.makeText(
                            context,
                            "Password must be at least 6 characters",
                            android.widget.Toast.LENGTH_SHORT
                        ).show()
                    }

                    else -> {
                        authViewModel.signup(
                            username,
                            email,
                            password,
                            confirmPassword,
                            onSuccess = {
                                navController.navigate("login")
                            }
                        )
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = GlowBrown
            )
        ) {
            Text(
                text = "Create Account  →",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = GlowWhite
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Divider
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(
                modifier = Modifier.weight(1f),
                color = GlowRose
            )

            Text(
                text = "  OR  ",
                color = GlowBrown,
                fontSize = 13.sp
            )

            HorizontalDivider(
                modifier = Modifier.weight(1f),
                color = GlowRose
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Google authentication button
        OutlinedButton(
            onClick = {
                scope.launch {
                    try {
                        signInWithGoogle(context)
                    } catch (e: Exception) {
                        android.widget.Toast.makeText(
                            context,
                            e.localizedMessage ?: "Google sign-in failed",
                            android.widget.Toast.LENGTH_LONG
                        ).show()
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp),
            shape = RoundedCornerShape(15.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = GlowWhite,
                contentColor = GlowBrown
            ),
            border = androidx.compose.foundation.BorderStroke(
                1.dp,
                GlowRose
            )
        ) {
            Text(
                text = "G",
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold,
                color = GlowBrown
            )

            Spacer(modifier = Modifier.width(12.dp))

            Text(
                text = "Continue with Google",
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.height(25.dp))

        // Login navigation
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already have an account? ",
                color = GlowBrown,
                fontSize = 14.sp
            )

            Text(
                text = "Log In",
                color = GlowRose,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                modifier = Modifier.clickable {
                    navController.popBackStack()
                }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun glowTextFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedTextColor = GlowBrown,
    unfocusedTextColor = GlowBrown,
    focusedBorderColor = GlowBrown,
    unfocusedBorderColor = GlowRose,
    focusedLabelColor = GlowBrown,
    unfocusedLabelColor = GlowBrown,
    focusedLeadingIconColor = GlowBrown,
    unfocusedLeadingIconColor = GlowRose,
    focusedTrailingIconColor = GlowBrown,
    unfocusedTrailingIconColor = GlowRose,
    cursorColor = GlowBrown,
    focusedContainerColor = GlowWhite,
    unfocusedContainerColor = GlowWhite
)

@Preview(showBackground = true)
@Composable
fun RegisterScreenPreview() {
    GlowStatTheme {
        RegisterScreen(rememberNavController())
    }
}
