package com.beauty.glowstat.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.compose.ui.tooling.preview.Preview
import com.beauty.glowstat.ui.theme.GlowStatTheme
import androidx.navigation.compose.rememberNavController

@Composable
fun PaymentsScreen(
    navController: NavController,
    service: String = "Lash Extensions",
    date: String = "2025-03-10",
    time: String = "10:00 AM",
    price: Int = 1500
) {
    val brown = Color(0xFF603626)
    val pink = Color(0xFFF5C9CE)

    var paymentMethod by remember {
        mutableStateOf("M-Pesa")
    }

    var paymentComplete by remember {
        mutableStateOf(false)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(22.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        Text(
            "Complete Your Booking",
            fontSize = 27.sp,
            color = brown
        )

        Text(
            "Appointment Summary",
            fontSize = 20.sp,
            color = brown
        )

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFFFFF5EF)
            ),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Service: $service")
                Text("Date: $date")
                Text("Time: $time")
                HorizontalDivider(color = pink)
                Text(
                    "Total Amount: KSh $price",
                    fontSize = 20.sp,
                    color = brown
                )
            }
        }

        Text(
            "Select Payment Method",
            fontSize = 20.sp,
            color = brown
        )

        listOf("M-Pesa", "Debit/Credit Card").forEach { method ->
            FilterChip(
                selected = paymentMethod == method,
                onClick = { paymentMethod = method },
                label = { Text(method) }
            )
        }

        Button(
            onClick = {
                paymentComplete = true
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = brown
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                "PAY KSh $price",
                color = Color.White
            )
        }

        if (paymentComplete) {

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = pink
                )
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        "Booking Successful!",
                        fontSize = 22.sp,
                        color = brown
                    )

                    Text(
                        "Your $service appointment is booked for $date at $time."
                    )

                    Text(
                        "Payment method: $paymentMethod"
                    )

                    Button(
                        onClick = {
                            navController.navigate("home") {
                                popUpTo("home") {
                                    inclusive = false
                                }
                                launchSingleTop = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = brown
                        )
                    ) {
                        Text("BACK TO HOME", color = Color.White)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PaymentsScreenPreview() {
    GlowStatTheme {
        PaymentsScreen(rememberNavController())
    }
}
