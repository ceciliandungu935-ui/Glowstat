package com.beauty.glowstat.screens.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.beauty.glowstat.R
import com.beauty.glowstat.data.AuthViewModel
import com.beauty.glowstat.screens.navigations.ROUT_REGISTER
import com.beauty.glowstat.ui.theme.GlowStatTheme

// GlowStat colour palette
private val GlowCream = Color(0xFFFFF5EF)
private val GlowPink = Color(0xFFF5C9CE)
private val GlowBrown = Color(0xFF603626)
private val GlowRose = Color(0xFFC98289)
private val GlowWhite = Color(0xFFFFFBF8)

@Composable
fun LoginScreen(navController: NavController) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var rememberMe by remember { mutableStateOf(false) }
    var passwordVisible by remember { mutableStateOf(false) }

    val context = LocalContext.current

    val authViewModel = remember(navController, context) {
        AuthViewModel(
            navController = navController,
            context = context
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GlowCream)
            .verticalScroll(rememberScrollState())
    ) {

        // BEAUTY HERO SECTION
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(245.dp)
                .background(GlowPink)
        ) {

            Image(
                painter = painterResource(R.drawable.theglowstatmodel),
                contentDescription = "GlowStat beauty portrait",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .background(GlowCream.copy(alpha = 0.92f))
                    .padding(20.dp)
            ) {

                Text(
                    text = "✿ GlowStat",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = GlowBrown
                )

                Text(
                    text = "BOOK  •  BEAUTY  •  GLOW",
                    fontSize = 11.sp,
                    letterSpacing = 3.sp,
                    color = GlowBrown
                )
            }
        }

        // LOGIN FORM
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 25.dp, vertical = 28.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Welcome back ♡",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = GlowBrown,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Sign in to continue your beauty journey",
                fontSize = 14.sp,
                color = GlowBrown.copy(alpha = 0.75f),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(30.dp))

            // EMAIL FIELD
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        Icons.Default.Email,
                        contentDescription = "Email",
                        tint = GlowBrown
                    )
                },
                label = { Text("Email address") },
                placeholder = { Text("Enter your email") },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                singleLine = true,
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GlowBrown,
                    unfocusedBorderColor = GlowPink,
                    focusedLabelColor = GlowBrown,
                    cursorColor = GlowBrown,
                    focusedContainerColor = GlowWhite,
                    unfocusedContainerColor = GlowWhite
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            // PASSWORD FIELD
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        Icons.Default.Lock,
                        contentDescription = "Password",
                        tint = GlowBrown
                    )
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
                placeholder = { Text("Enter your password") },
                visualTransformation = if (passwordVisible)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
                singleLine = true,
                shape = RoundedCornerShape(18.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = GlowBrown,
                    unfocusedBorderColor = GlowPink,
                    focusedLabelColor = GlowBrown,
                    cursorColor = GlowBrown,
                    focusedContainerColor = GlowWhite,
                    unfocusedContainerColor = GlowWhite
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // REMEMBER ME AND FORGOT PASSWORD
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = rememberMe,
                        onCheckedChange = { rememberMe = it },
                        colors = CheckboxDefaults.colors(
                            checkedColor = GlowBrown,
                            uncheckedColor = GlowRose
                        )
                    )

                    Text(
                        text = "Remember me",
                        fontSize = 12.sp,
                        color = GlowBrown
                    )
                }

                TextButton(
                    onClick = { /* Add password recovery later */ }
                ) {
                    Text(
                        text = "Forgot password?",
                        color = GlowBrown,
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            // LOGIN BUTTON
            Button(
                onClick = {
                    if (email.isNotBlank() && password.isNotBlank()) {
                        authViewModel.login(
                            email,
                            password,
                            onSuccess = {
                                navController.navigate("home")
                            }


                            )

                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(30.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = GlowBrown
                )
            ) {

                Text(
                    text = "Log In  →",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(25.dp))

            // REGISTRATION OPTION
            Row(
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Don't have an account?",
                    color = GlowBrown,
                    fontSize = 13.sp
                )

                TextButton(
                    onClick = {
                        navController.navigate(ROUT_REGISTER)
                    }
                ) {
                    Text(
                        text = "Register",
                        color = GlowRose,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "LOOK GOOD. FEEL GREAT. ♡",
                fontSize = 11.sp,
                letterSpacing = 2.sp,
                color = GlowBrown.copy(alpha = 0.7f)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    GlowStatTheme {
        LoginScreen(rememberNavController())
    }
}
