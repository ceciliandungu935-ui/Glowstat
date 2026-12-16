package com.beauty.glowstat.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Spa
import androidx.compose.runtime.*
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.beauty.glowstat.R
import com.beauty.glowstat.glowstatcolours.GlowStatColors

data class OnboardingPage(
    val imageRes: Int,
    val title: String,
    val description: String,
    val tag: String
)

@Composable
fun OnBoarding1Screen(navController: NavController, initialPage: Int = 0) {
    var currentPage by remember { mutableIntStateOf(initialPage) }

    val pages = listOf(
        OnboardingPage(
            imageRes = R.drawable.img_tipsandgel,
            title = "Your Beauty, Your Way.",
            description = "Discover your favourite beauty services and find the perfect look for you.",
            tag = "EXPLORE BEAUTY"
        ),
        OnboardingPage(
            imageRes = R.drawable.facial,
            title = "Beauty at Your Fingertips.",
            description = "Browse services, compare prices and book your appointments effortlessly.",
            tag = "EASY BOOKING"
        ),
        OnboardingPage(
            imageRes = R.drawable.classy_lashes,
            title = "It's Your Time to Glow.",
            description = "Your beauty journey starts here. Let's make every appointment special.",
            tag = "WELCOME TO GLOWSTAT"
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GlowStatColors.Cream)
            .padding(25.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        // Brand name
        Text(
            text = "GlowStat ♡",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = GlowStatColors.Brown
        )

        Spacer(modifier = Modifier.height(35.dp))

        // Main illustration area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(
                    GlowStatColors.Pink.copy(alpha = 0.45f),
                    RoundedCornerShape(30.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            AnimatedContent(
                targetState = currentPage,
                transitionSpec = {
                    fadeIn() togetherWith fadeOut()
                },
                label = "Onboarding transition"
            ) { page ->
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.padding(20.dp)
                ) {
                    Image(
                        painter = painterResource(pages[page].imageRes),
                        contentDescription = "Onboarding Image",
                        modifier = Modifier
                            .height(260.dp)
                            .width(260.dp)
                    )
                    Spacer(modifier = Modifier.height(30.dp))

                    Icon(
                        imageVector = when (page) {
                            0 -> Icons.Default.Spa
                            1 -> Icons.Default.CalendarMonth
                            else -> Icons.Default.Favorite
                        },
                        contentDescription = null,
                        tint = GlowStatColors.Brown,
                        modifier = Modifier.size(50.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = pages[page].tag,
                        color = GlowStatColors.Rose,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Heading
        AnimatedContent(
            targetState = currentPage,
            label = "Onboarding heading"
        ) { page ->
            Text(
                text = pages[page].title,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = GlowStatColors.Brown,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Description
        Text(
            text = pages[currentPage].description,
            fontSize = 15.sp,
            color = GlowStatColors.Brown.copy(alpha = 0.8f),
            textAlign = TextAlign.Center,
            lineHeight = 23.sp
        )

        Spacer(modifier = Modifier.height(30.dp))

        // Page indicators
        Row(
            horizontalArrangement = Arrangement.spacedBy(9.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(3) { index ->
                Box(
                    modifier = Modifier
                        .size(
                            width = if (currentPage == index) 25.dp else 9.dp,
                            height = 9.dp
                        )
                        .background(
                            color = if (currentPage == index)
                                GlowStatColors.Brown
                            else GlowStatColors.Pink,
                            shape = CircleShape
                        )
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        // Next / Get Started
        Button(
            onClick = {
                if (currentPage < 2) {
                    currentPage++
                } else {
                    navController.navigate("login") {
                        popUpTo("onboarding") {
                            inclusive = true
                        }
                    }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(30.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = GlowStatColors.Brown
            )
        ) {
            Text(
                text = if (currentPage == 2)
                    "Get Started  →"
                else "Next  →",
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(15.dp))

        // Skip and login
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = {
                    currentPage = 2
                }
            ) {
                Text(
                    "Skip",
                    color = GlowStatColors.Brown
                )
            }

            TextButton(
                onClick = {
                    navController.navigate("login")
                }
            ) {
                Text(
                    "Already a member? Log In",
                    color = GlowStatColors.Brown,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}



@Composable
fun OnBoarding2Screen(navController: NavController) {
    OnBoarding1Screen(navController, initialPage = 1)
}

@Composable
fun OnBoarding3Screen(navController: NavController) {
    OnBoarding1Screen(navController, initialPage = 2)
}
