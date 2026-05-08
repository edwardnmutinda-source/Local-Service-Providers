package com.edard.localserviceproviders.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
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
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.edard.localserviceproviders.R

// ---------------- DATA ----------------
data class ServiceItem(val name: String, val image: Int, val route: String)

// ---------------- MAIN ENTRY ----------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    Scaffold(
        containerColor = Color(0xFF0F172A),
        contentWindowInsets = WindowInsets.safeDrawing,

        // 🔹 TOP BAR
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0F172A)
                ),
                title = {},
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Menu, null, tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Search, null, tint = Color.White)
                    }
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Settings, null, tint = Color.White)
                    }
                }
            )
        },

        // 🔹 BOTTOM BAR
        bottomBar = {
            NavigationBar(containerColor = Color(0xFF0F172A)) {

                BottomNavItem("home", Icons.Default.Home, navController)
                BottomNavItem("upload", Icons.Default.CloudUpload, navController)
                BottomNavItem("profile", Icons.Default.Person, navController)
            }
        }

    ) { padding ->

        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {

            composable("home") { HomeScreen(navController) }
            composable("upload") { UploadScreen() }
            composable("profile") { ProfileScreen() }

            // services
            composable("plumbers") { ServiceScreen("Plumbers") }
            composable("electricians") { ServiceScreen("Electricians") }
            composable("mechanics") { ServiceScreen("Mechanics") }
            composable("painters") { ServiceScreen("Painters") }
            composable("carwash") { ServiceScreen("Car Washers") }
            composable("carpenters") { ServiceScreen("Carpenters") }
            composable("masons") { ServiceScreen("Masons") }
            composable("phone_repair") { ServiceScreen("Phone Repair") }
        }
    }
}

// ---------------- BOTTOM NAV ITEM ----------------
@Composable
fun RowScope.BottomNavItem(
    route: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    navController: NavHostController
) {

    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    NavigationBarItem(
        selected = currentRoute == route,
        onClick = {
            navController.navigate(route) {
                popUpTo("home")
                launchSingleTop = true
            }
        },
        icon = {
            Icon(
                icon,
                contentDescription = route,
                tint = if (currentRoute == route) Color(0xFF60A5FA) else Color.White
            )
        },
        label = {
            Text(
                route.replaceFirstChar { it.uppercase() },
                color = if (currentRoute == route) Color(0xFF60A5FA) else Color.White
            )
        }
    )
}

// ---------------- HOME ----------------
@Composable
fun HomeScreen(navController: NavHostController) {

    val services = listOf(
        ServiceItem("Plumbers", R.drawable.plumber, "plumbers"),
        ServiceItem("Electricians", R.drawable.electrician, "electricians"),
        ServiceItem("Mechanics", R.drawable.mechanic, "mechanics"),
        ServiceItem("Painters", R.drawable.painter, "painters"),
        ServiceItem("Car Washers", R.drawable.carwash, "carwash"),
        ServiceItem("Carpenters", R.drawable.carpenter, "carpenters"),
        ServiceItem("Masons", R.drawable.mason, "masons"),
        ServiceItem("Phone Repair", R.drawable.phone_repair, "phone_repair")
    )

    val gradient = Brush.verticalGradient(
        listOf(
            Color(0xFF0F172A),
            Color(0xFF1E3A8A),
            Color(0xFF60A5FA)
        )
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier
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

// ---------------- OTHER SCREENS ----------------
@Composable
fun UploadScreen() {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A)),
        contentAlignment = Alignment.Center
    ) {
        Text("Upload Screen", color = Color.White)
    }
}

@Composable
fun ProfileScreen() {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A)),
        contentAlignment = Alignment.Center
    ) {
        Text("Profile Screen", color = Color.White)
    }
}

@Composable
fun ServiceScreen(title: String) {
    Box(
        Modifier
            .fillMaxSize()
            .background(Color(0xFF0F172A)),
        contentAlignment = Alignment.Center
    ) {
        Text(title, color = Color.White)
    }
}

// ---------------- PREVIEW ----------------
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AppPreview() {
    MaterialTheme {
        AppNavigation()
    }
}