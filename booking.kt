package com.beauty.glowstat.screens

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import com.beauty.glowstat.screens.navigations.ROUT_PAYMENTSSCREEN
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll





private val GlowBrown = Color(0xFF603626)
private val GlowPink = Color(0xFFF5C9CE)
private val GlowCream = Color(0xFFFFF5EF)
private val GlowRose = Color(0xFFC98289)

@Composable
fun BookingScreen(navController: NavHostController) {

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    var selectedDate by remember { mutableStateOf("") }
    var selectedTime by remember { mutableStateOf("") }
    var selectedService by remember { mutableStateOf("Lash Extensions") }
    var selectedPrice by remember { mutableIntStateOf(1500) }

    val services = listOf(
        "Lash Extensions" to 1500,
        "Nail Treatment" to 1200,
        "Hair Styling" to 2000,
        "Facial Treatment" to 1800
    )

    val times = listOf(
        "9:00 AM",
        "10:00 AM",
        "11:00 AM",
        "12:00 PM",
        "2:00 PM",
        "3:00 PM",
        "4:00 PM"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        Text(
            text = "Book Your Appointment",
            fontSize = 27.sp,
            color = GlowBrown
        )

        Text(
            text = "Choose your preferred beauty service.",
            color = GlowBrown
        )

        Text("Select Service", color = GlowBrown)

        services.forEach { service ->
            FilterChip(
                selected = selectedService == service.first,
                onClick = {
                    selectedService = service.first
                    selectedPrice = service.second
                },
                label = {
                    Text("${service.first} - KSh ${service.second}")
                }
            )
        }

        HorizontalDivider(color = GlowPink)

        Text(
            text = "Choose Appointment Date",
            color = GlowBrown,
            fontSize = 18.sp
        )

        Button(
            onClick = {
                DatePickerDialog(
                    context,
                    { _, year, month, day ->
                        selectedDate = String.format(
                            Locale.getDefault(),
                            "%04d-%02d-%02d",
                            year,
                            month + 1,
                            day
                        )
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                ).apply {
                    datePicker.minDate =
                        Calendar.getInstance().timeInMillis
                }.show()
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = GlowBrown
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                if (selectedDate.isEmpty())
                    "OPEN CALENDAR"
                else selectedDate,
                color = Color.White
            )
        }

        Text(
            text = "Choose Appointment Time",
            color = GlowBrown,
            fontSize = 18.sp
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(times) { time ->
                FilterChip(
                    selected = selectedTime == time,
                    onClick = { selectedTime = time },
                    label = { Text(time) }
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Booking Summary",
            fontSize = 20.sp,
            color = GlowBrown
        )

        Text("Service: $selectedService")
        Text("Date: ${selectedDate.ifEmpty { "Not selected" }}")
        Text("Time: ${selectedTime.ifEmpty { "Not selected" }}")
        Text("Total: KSh $selectedPrice")

        Button(
            onClick = {
                navController.currentBackStackEntry
                    ?.savedStateHandle?.set(
                        "appointmentDate", selectedDate
                    )
                navController.currentBackStackEntry
                    ?.savedStateHandle?.set(
                        "appointmentTime", selectedTime
                    )
                navController.currentBackStackEntry
                    ?.savedStateHandle?.set(
                        "appointmentService", selectedService
                    )
                navController.currentBackStackEntry
                    ?.savedStateHandle?.set(
                        "appointmentPrice", selectedPrice
                    )

                navController.navigate(ROUT_PAYMENTSSCREEN)
            },
            enabled = selectedDate.isNotEmpty() &&
                    selectedTime.isNotEmpty(),
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = GlowBrown
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text(
                "CONFIRM & PROCEED TO PAYMENT",
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BookingScreenPreview() {
    BookingScreen(rememberNavController())
}
