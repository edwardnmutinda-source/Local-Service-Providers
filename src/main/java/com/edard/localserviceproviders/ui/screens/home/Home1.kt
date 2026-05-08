package com.edard.localserviceproviders.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.edard.localserviceproviders.R
import com.edard.localserviceproviders.navigation.ROUTE_CARPENTER
import com.edard.localserviceproviders.navigation.ROUTE_CARWASHER
import com.edard.localserviceproviders.navigation.ROUTE_ELECTRICIAN
import com.edard.localserviceproviders.navigation.ROUTE_HOME
import com.edard.localserviceproviders.navigation.ROUTE_HOME1
import com.edard.localserviceproviders.navigation.ROUTE_MASON
import com.edard.localserviceproviders.navigation.ROUTE_MECHANIC
import com.edard.localserviceproviders.navigation.ROUTE_PAINTER
import com.edard.localserviceproviders.navigation.ROUTE_PHONEREPAIR
import com.edard.localserviceproviders.navigation.ROUTE_PLUMBER
import com.edard.localserviceproviders.navigation.ROUTE_PROFILE
import com.edard.localserviceproviders.navigation.ROUTE_UPLOAD

// ---------------- DATA ----------------

// ---------------- COLORS (replace with your theme if you already have) ----------------
val newOrange = Color(0xFF0F172A)
val newWhite = Color.White

// ---------------- MAIN SCREEN ----------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home1(navController: NavController) {

    var selectedIndex by remember { mutableStateOf(1) }

    val services = listOf(
        ServiceItem("Plumbers", R.drawable.plumber, ROUTE_PLUMBER),
        ServiceItem("Electricians", R.drawable.electrician, ROUTE_ELECTRICIAN),
        ServiceItem("Mechanics", R.drawable.mechanic, ROUTE_MECHANIC),
        ServiceItem("Painters", R.drawable.painter, ROUTE_PAINTER),
        ServiceItem("Car Washers", R.drawable.carwash, ROUTE_CARWASHER),
        ServiceItem("Carpenters", R.drawable.carpenter, ROUTE_CARPENTER),
        ServiceItem("Masons", R.drawable.mason, ROUTE_MASON),
        ServiceItem("Phone Repair", R.drawable.phone_repair, ROUTE_PHONEREPAIR)
    )

    val gradient = Brush.verticalGradient(
        listOf(Color(0xFF0F172A), Color(0xFF1E3A8A), Color(0xFF60A5FA))
    )

    Scaffold(

        // ---------------- TOP BAR ----------------
        topBar = {
            TopAppBar(
                title = { Text("Home", color = newWhite) },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Menu, contentDescription = null, tint = newWhite)
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Search, contentDescription = null, tint = newWhite)
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Settings, contentDescription = null, tint = newWhite)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = newOrange
                )
            )
        },

        // ---------------- BOTTOM BAR ----------------
        bottomBar = {
            NavigationBar(containerColor = newOrange) {

                NavigationBarItem(
                    selected = selectedIndex == 0,
                    onClick = {
                        selectedIndex = 0
                        navController.navigate(ROUTE_HOME1)
                    },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text("Home") }
                )

                NavigationBarItem(
                    selected = selectedIndex == 1,
                    onClick = {
                        selectedIndex = 1
                        navController.navigate(ROUTE_UPLOAD)
                    },
                    icon = { Icon(Icons.Default.CloudUpload, null) },
                    label = { Text("Upload") }
                )

                NavigationBarItem(
                    selected = selectedIndex == 2,
                    onClick = {
                        selectedIndex = 2
                        navController.navigate(ROUTE_PROFILE)
                    },
                    icon = { Icon(Icons.Default.Person, null) },
                    label = { Text("Profile") }
                )
            }
        }

    ) { padding ->

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(gradient)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            item(span = { GridItemSpan(2) }) {
                Text(
                    "Choose a Service",
                    color = Color.White,
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

            items(services) { service ->
                Card(
                    shape = RoundedCornerShape(20.dp),
                    modifier = Modifier
                        .height(170.dp)
                        .clickable { navController.navigate(service.route) }
                ) {
                    Box {

                        Image(
                            painter = painterResource(service.image),
                            contentDescription = service.name,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.Transparent, Color.Black.copy(0.7f))
                                    )
                                )
                        )

                        Text(
                            service.name,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(12.dp)
                        )
                    }
                }
            }
        }
    }
}

// ---------------- PREVIEW ----------------
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Home1Preview() {
    Home1(rememberNavController())
}