package com.edard.localserviceproviders.ui.screens.scaffold

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.edard.localserviceproviders.navigation.ROUTE_HOME
import com.edard.localserviceproviders.navigation.ROUTE_PROFILE
import com.edard.localserviceproviders.navigation.ROUTE_UPLOAD

// ---------------- COLORS ----------------
val PurplePrimary = Color(0xFF7B1FA2)
val PurpleLight = Color(0xFFE1BEE7)
val PurpleBg = Color(0xFFF3E5F5)

// ---------------- MAIN SCAFFOLD ----------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldScreen(navController: NavController) {

    val innerNavController = rememberNavController()

    Scaffold(
        containerColor = PurpleBg,

        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {

                BottomNavItem(ROUTE_HOME, "Home", Icons.Default.Home, innerNavController)
                BottomNavItem(ROUTE_UPLOAD, "Upload", Icons.Default.AddCircle, innerNavController)
                BottomNavItem(ROUTE_PROFILE, "Profile", Icons.Default.Person, innerNavController)
            }
        },

        floatingActionButton = {
            FloatingActionButton(
                onClick = { innerNavController.navigate("upload") },
                containerColor = PurplePrimary,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "", tint = Color.White)
            }
        }

    ) { padding ->

        NavHost(
            navController = innerNavController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {

            composable("home") { HomeScreen() }
            composable("upload") { UploadScreen() }
            composable("profile") { ProfileScreen() }
        }
    }
}

// ---------------- BOTTOM ITEM ----------------
@Composable
fun RowScope.BottomNavItem(
    route: String,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    navController: NavHostController
) {
    val currentRoute = currentRoute(navController)

    NavigationBarItem(
        selected = currentRoute == route,
        onClick = { navController.navigate(route) },
        icon = { Icon(icon, contentDescription = label) },
        label = { Text(label) }
    )
}

// ---------------- ROUTE HELPER ----------------
@Composable
fun currentRoute(navController: NavHostController): String? {
    val entry by navController.currentBackStackEntryAsState()
    return entry?.destination?.route
}

// ---------------- HOME SCREEN ----------------
@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PurpleBg)
            .padding(20.dp)
    ) {

        Text(
            "Welcome Back 👋",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = PurplePrimary
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = PurpleLight),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("🔥 Style Tip", fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))
                Text("Combine neutral tones with bold pieces for a standout look.")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("Trending Fits", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(10.dp))

        repeat(3) {
            Card(
                shape = MaterialTheme.shapes.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Text(
                    "✨ Outfit Inspiration ${it + 1}",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
}

// ---------------- UPLOAD SCREEN ----------------
@Composable
fun UploadScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PurpleBg),
        contentAlignment = Alignment.Center
    ) {

        Card(
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier.padding(20.dp)
        ) {

            Column(
                modifier = Modifier.padding(30.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Icon(
                    Icons.Default.CloudUpload,
                    contentDescription = "",
                    tint = PurplePrimary,
                    modifier = Modifier.size(40.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text("Upload Your Look", fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = {},
                    colors = ButtonDefaults.buttonColors(containerColor = PurplePrimary)
                ) {
                    Text("Select Image")
                }
            }
        }
    }
}

// ---------------- PROFILE SCREEN ----------------
@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PurpleBg)
            .padding(16.dp)
    ) {

        Text("Profile", fontSize = 22.sp, fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth()
        ) {

            Box(
                modifier = Modifier
                    .size(90.dp)
                    .background(PurpleLight, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = "", tint = PurplePrimary)
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text("Edard User", fontWeight = FontWeight.Bold)
            Text("Style Explorer", fontSize = 12.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            QuickButton("Closet")
            QuickButton("Stats")
            QuickButton("Reports")
        }

        Spacer(modifier = Modifier.height(20.dp))

        ProfileItem("Bookmarks", "2")
        ProfileItem("Notifications")
        ProfileItem("Personal Info")
    }
}

// ---------------- SMALL COMPONENTS ----------------
@Composable
fun QuickButton(text: String) {
    Card(
        modifier = Modifier
            .height(50.dp)
            .width(100.dp),
        colors = CardDefaults.cardColors(containerColor = PurpleLight)
    ) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Text(text, fontSize = 12.sp)
        }
    }
}

@Composable
fun ProfileItem(title: String, badge: String? = null) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, contentDescription = "", tint = PurplePrimary)
                Spacer(modifier = Modifier.width(10.dp))
                Text(title)
            }

            if (badge != null) {
                Box(
                    modifier = Modifier
                        .background(PurplePrimary, CircleShape)
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(badge, color = Color.White)
                }
            }
        }
    }
}

// ---------------- PREVIEW ----------------
@Preview(showBackground = true)
@Composable
fun ScaffoldScreenPreview() {
    ScaffoldScreen(rememberNavController())
}