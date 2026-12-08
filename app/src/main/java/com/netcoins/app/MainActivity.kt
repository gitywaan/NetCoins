
package com.netcoins.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101B2D)
private val Green = Color(0xFF19C784)
private val CardColor = Color(0xFF1B2A40)
private val White = Color(0xFFF5F7FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NetCoinsApp()
        }
    }
}

@Composable
fun NetCoinsApp() {
    var search by remember { mutableStateOf("") }
    var selectedTab by remember { mutableStateOf("Discover") }

    val categories = listOf(
        "Paid Surveys" to "Earn by sharing your opinions",
        "Microtasks" to "Complete small online tasks",
        "Freelancing" to "Find remote work opportunities",
        "Video Rewards" to "Discover video reward platforms",
        "Affiliate Marketing" to "Earn through referrals",
        "Content Creation" to "Explore creator opportunities",
        "Digital Products" to "Sell digital creations",
        "Online Tutoring" to "Teach and share knowledge",
        "Website Testing" to "Test websites and apps",
        "AI Training" to "Explore AI evaluation work",
        "Cashback & Rewards" to "Discover shopping rewards",
        "Gaming" to "Explore gaming opportunities"
    )

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Green,
            background = Navy,
            surface = CardColor,
            onPrimary = Navy,
            onBackground = White,
            onSurface = White
        )
    ) {
        Scaffold(
            containerColor = Navy,
            bottomBar = {
                NavigationBar(
                    containerColor = CardColor
                ) {
                    listOf("Discover", "Browser", "Saved", "Earnings").forEach { tab ->
                        NavigationBarItem(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            icon = {},
                            label = { Text(tab) }
                        )
                    }
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Spacer(Modifier.height(20.dp))
                    Text(
                        "NetCoins",
                        color = Green,
                        fontSize = 30.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Discover opportunities. Earn worldwide.",
                        color = White.copy(alpha = 0.75f)
                    )
                }

                item {
                    OutlinedTextField(
                        value = search,
                        onValueChange = { search = it },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = {
                            Text("Search earning opportunities...")
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(16.dp)
                    )
                }

                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Green
                        ),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(Modifier.padding(18.dp)) {
                            Text(
                                "YOUR EARNING JOURNEY",
                                color = Navy,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                "Explore 12 earning categories",
                                color = Navy,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Find opportunities that match your country.",
                                color = Navy
                            )
                        }
                    }
                }

                item {
                    Text(
                        "Explore categories",
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(categories.filter {
                    it.first.contains(search, ignoreCase = true) ||
                    it.second.contains(search, ignoreCase = true)
                }) { category ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = CardColor
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(
                                    category.first,
                                    fontWeight = FontWeight.Bold,
                                    color = White,
                                    fontSize = 16.sp
                                )
                                Text(
                                    category.second,
                                    color = White.copy(alpha = 0.65f),
                                    fontSize = 13.sp
                                )
                            }
                            Text(
                                "›",
                                color = Green,
                                fontSize = 28.sp
                            )
                        }
                    }
                }

                item {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        "NetCoins is free to use.",
                        color = Green,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(20.dp))
                }
            }
        }
    }
}
