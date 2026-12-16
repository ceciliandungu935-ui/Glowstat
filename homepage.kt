package com.beauty.glowstat.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.beauty.glowstat.R
import com.beauty.glowstat.ui.theme.GlowStatTheme
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.rememberCoroutineScope
import com.beauty.glowstat.screens.navigations.ROUT_BOOKINGSCREEN
import com.beauty.glowstat.screens.navigations.ROUT_PAYMENTSSCREEN
import kotlinx.coroutines.launch



private val Cream = Color(0xFFFFF5EF)
private val Pink = Color(0xFFF5C9CE)
private val Brown = Color(0xFF603626)
private val Rose = Color(0xFFC98289)
private val White = Color(0xFFFFFBF8)

private data class BeautyService(
    val name: String,
    val category: String,
    val price: Int,
    val duration: String,
    val imageRes: Int
)

@SuppressLint("NewApi")
@Composable
fun Homescreen(navController: NavController) {

    val services = listOf(
        BeautyService("Classic Lashes", "Lashes", 1500, "1 hour", R.drawable.classy_lashes),
        BeautyService("Volume Lashes", "Lashes", 2500, "1.5 hours", R.drawable.volumelashes),
        BeautyService("Gel Manicure", "Nails", 500, "45 minutes", R.drawable.plainnailsfor500),
        BeautyService("Luxury Facial", "Skincare", 2500, "1 hour", R.drawable.facial),
        BeautyService("Hair Styling", "Hair", 2500, "1 hour", R.drawable.fulaniboho),
        BeautyService("Soft Glam Makeup", "Makeup", 2000, "1 hour", R.drawable.softglam)
    )

    val categories = listOf("All", "Lashes", "Nails", "Hair", "Skincare", "Makeup")

    var selectedCategory by remember { mutableStateOf("All") }
    var searchText by remember { mutableStateOf("") }
    var selectedService by remember { mutableStateOf<BeautyService?>(null) }
    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
    var selectedTime by remember { mutableStateOf("") }
    var bookingMessage by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()


    val dates = (0..6).map { LocalDate.now().plusDays(it.toLong()) }
    val times = listOf(
        "9:00 AM", "10:00 AM", "11:00 AM",
        "12:00 PM", "2:00 PM", "3:00 PM", "4:00 PM"
    )

    val filteredServices = services.filter {
        (selectedCategory == "All" || it.category == selectedCategory) &&
                it.name.contains(searchText, ignoreCase = true)
    }

    Scaffold(
        containerColor = Cream
    ) { padding ->

        LazyColumn(
                state = listState,
                   modifier = Modifier
                .padding(padding),
            contentPadding = PaddingValues(
                start = 20.dp,
                end = 20.dp,
                top = 24.dp,
                bottom = 35.dp
            ),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // HEADER
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            "WELCOME TO",
                            color = Rose,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "GlowStat.",
                            color = Brown,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Your beauty, our passion.",
                            color = Brown.copy(alpha = 0.7f),
                            fontSize = 13.sp
                        )
                    }

                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .background(Pink, RoundedCornerShape(50)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("♡", fontSize = 28.sp, color = Brown)
                    }
                }
            }

            // PROMOTIONAL BANNER
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Brown
                    ),
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            "YOUR MOMENT TO GLOW ✨",
                            color = Pink,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Beauty begins with you.",
                            color = White,
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Discover your next favourite beauty treatment.",
                            color = White.copy(alpha = 0.85f),
                            fontSize = 13.sp
                        )
                    }
                }
            }

            // SEARCH
            item {
                OutlinedTextField(
                    value = searchText,
                    onValueChange = { searchText = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Search beauty services...") },
                    singleLine = true,
                    shape = RoundedCornerShape(15.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Rose,
                        unfocusedBorderColor = Pink,
                        focusedContainerColor = White,
                        unfocusedContainerColor = White
                    )
                )
            }

            // CATEGORIES
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        "Explore categories",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = Brown
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(9.dp)
                    ) {
                        items(categories) { category ->
                            FilterChip(
                                selected = selectedCategory == category,
                                onClick = { selectedCategory = category },
                                label = { Text(category) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Brown,
                                    selectedLabelColor = White,
                                    containerColor = White,
                                    labelColor = Brown
                                )
                            )
                        }
                    }
                }
            }

            // SERVICES
            item {
                Text(
                    "Our popular services",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    color = Brown
                )
            }

            items(filteredServices) { service ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            selectedService = service
                            selectedTime = ""
                            bookingMessage = ""
                        },
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = White
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(65.dp)
                                .background(Pink, RoundedCornerShape(15.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(service.imageRes),
                                contentDescription = service.name,
                                modifier = Modifier
                                    .size(55.dp)
                                    .clip(RoundedCornerShape(10.dp)),
                                contentScale = ContentScale.Crop
                            )
                        }

                        Spacer(Modifier.width(14.dp))

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                service.name,
                                color = Brown,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp
                            )
                            Text(
                                service.duration,
                                color = Brown.copy(alpha = 0.65f),
                                fontSize = 12.sp
                            )
                            Text(
                                "KSh ${service.price}",
                                color = Rose,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Button(
                            onClick = {
                                selectedService = service
                                selectedTime = ""
                                bookingMessage = ""

                                scope.launch {
                                    listState.animateScrollToItem(
                                        5 + filteredServices.size
                                    )
                                }
                            },colors = ButtonDefaults.buttonColors(
                                containerColor = Brown
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Book", color = White)
                        }
                    }
                }
            }

            // BOOKING SECTION
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            White,
                            RoundedCornerShape(20.dp)
                        )
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(15.dp)
                ) {
                    Text(
                        "Book your appointment",
                        color = Brown,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    if (selectedService == null) {
                        Text(
                            "Choose one of our services above to get started.",
                            color = Brown.copy(alpha = 0.7f),
                            fontSize = 13.sp
                        )
                    } else {
                        Text(
                            "Selected service",
                            color = Brown.copy(alpha = 0.7f),
                            fontSize = 13.sp
                        )

                        Text(
                            selectedService!!.name,
                            color = Brown,
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp
                        )

                        Text(
                            "KSh ${selectedService!!.price} • ${selectedService!!.duration}",
                            color = Rose,
                            fontWeight = FontWeight.Bold
                        )

                        HorizontalDivider(color = Pink)

                        Text(
                            "Choose a date",
                            color = Brown,
                            fontWeight = FontWeight.Bold
                        )

                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(dates) { date ->
                                val selected = date == selectedDate

                                Column(
                                    modifier = Modifier
                                        .background(
                                            if (selected) Brown else Cream,
                                            RoundedCornerShape(12.dp)
                                        )
                                        .clickable {
                                            selectedDate = date
                                        }
                                        .padding(
                                            horizontal = 13.dp,
                                            vertical = 12.dp
                                        ),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        date.format(
                                            DateTimeFormatter.ofPattern("EEE")
                                        ),
                                        color = if (selected) White else Brown,
                                        fontSize = 12.sp
                                    )
                                    Text(
                                        date.dayOfMonth.toString(),
                                        color = if (selected) White else Brown,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp
                                    )
                                }
                            }
                        }

                        Text(
                            "Choose a time",
                            color = Brown,
                            fontWeight = FontWeight.Bold
                        )

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            times.chunked(3).forEach { timeRow ->
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    timeRow.forEach { time ->
                                        val selected = selectedTime == time

                                        Box(
                                            modifier = Modifier
                                                .weight(1f)
                                                .background(
                                                    if (selected) Brown else Cream,
                                                    RoundedCornerShape(10.dp)
                                                )
                                                .clickable {
                                                    selectedTime = time
                                                    bookingMessage = ""
                                                }
                                                .padding(vertical = 12.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                time,
                                                color = if (selected) White else Brown,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.Medium
                                            )
                                        }
                                    }

                                    repeat(3 - timeRow.size) {
                                        Spacer(Modifier.weight(1f))
                                    }
                                }
                            }
                        }

                        Button(
                            onClick = {
                                navController.currentBackStackEntry
                                    ?.savedStateHandle
                                    ?.set("appointmentService", selectedService!!.name)
                                navController.currentBackStackEntry
                                    ?.savedStateHandle
                                    ?.set("appointmentDate", selectedDate.toString())
                                navController.currentBackStackEntry
                                    ?.savedStateHandle
                                    ?.set("appointmentTime", selectedTime)
                                navController.currentBackStackEntry
                                    ?.savedStateHandle
                                    ?.set("appointmentPrice", selectedService!!.price)

                                navController.navigate(ROUT_BOOKINGSCREEN)
                            },
                            enabled = selectedTime.isNotBlank(),
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Brown,
                                disabledContainerColor = Pink
                            ),
                            shape = RoundedCornerShape(13.dp)
                        ) {
                            Text(
                                "CONFIRM & PROCEED TO PAYMENT",
                                color = White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }

                        if (bookingMessage.isNotBlank()) {
                            Text(
                                bookingMessage,
                                color = Brown,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            // FOOTER
            item {
                Text(
                    "GlowStat • Feel beautiful. Feel confident.",
                    color = Rose,
                    fontSize = 12.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 10.dp),
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomescreenPreview() {
    GlowStatTheme {
        Homescreen(rememberNavController())
    }
}
