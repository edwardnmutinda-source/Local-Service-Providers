package com.edard.localserviceproviders.ui.screens.profile

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

import com.edard.localserviceproviders.R

// 🔥 FIREBASE
import com.google.firebase.database.FirebaseDatabase

// ---------------- DATA MODEL ----------------
data class UserProfile(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val dob: String = "",
    val country: String = ""
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {

    // ---------------- COLORS ----------------
    val darkBlue = Color(0xFF0F172A)
    val mediumBlue = Color(0xFF1E3A8A)
    val lightBlue = Color(0xFF60A5FA)

    val gradient = Brush.verticalGradient(
        listOf(
            darkBlue,
            mediumBlue,
            lightBlue
        )
    )

    val context = LocalContext.current

    // 🔥 FIREBASE DATABASE
    val database = FirebaseDatabase.getInstance()
        .getReference("profiles")

    // ---------------- STATES ----------------
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("Kenya") }

    var isLoading by remember {
        mutableStateOf(false)
    }

    // ---------------- COUNTRY DROPDOWN ----------------
    var expanded by remember {
        mutableStateOf(false)
    }

    val countries = listOf(
        "Kenya",
        "Uganda",
        "Tanzania",
        "Nigeria",
        "South Africa",
        "Ghana"
    )

    Scaffold(

        containerColor = Color.Transparent,

        topBar = {
            TopAppBar(

                title = {
                    Text(
                        "Edit Profile",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                },

                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = darkBlue
                )
            )
        }

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
                .verticalScroll(rememberScrollState())
                .padding(paddingValues)
                .padding(horizontal = 20.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(20.dp))

            // ---------------- PROFILE IMAGE ----------------
            Image(
                painter = painterResource(id = R.drawable.client),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .border(
                        2.dp,
                        Color.White,
                        CircleShape
                    )
            )

            Spacer(modifier = Modifier.height(30.dp))

            // ---------------- NAME ----------------
            ProfileField(
                label = "Name",
                value = name,
                onValueChange = { name = it }
            )

            Spacer(modifier = Modifier.height(18.dp))

            // ---------------- EMAIL ----------------
            ProfileField(
                label = "Email",
                value = email,
                onValueChange = { email = it }
            )

            Spacer(modifier = Modifier.height(18.dp))

            // ---------------- PASSWORD ----------------
            Text(
                "Password",
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(6.dp))

            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = profileTextFieldColors()
            )

            Spacer(modifier = Modifier.height(18.dp))

            // ---------------- DATE OF BIRTH ----------------
            ProfileField(
                label = "Date of Birth",
                value = dob,
                onValueChange = { dob = it }
            )

            Spacer(modifier = Modifier.height(18.dp))

            // ---------------- COUNTRY ----------------
            Text(
                "Country/Region",
                color = Color.White,
                modifier = Modifier.fillMaxWidth(),
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(6.dp))

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = {
                    expanded = !expanded
                }
            ) {

                OutlinedTextField(
                    value = country,
                    onValueChange = {},
                    readOnly = true,
                    singleLine = true,

                    trailingIcon = {
                        Icon(
                            Icons.Default.KeyboardArrowDown,
                            contentDescription = null,
                            tint = Color.White
                        )
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),

                    shape = RoundedCornerShape(14.dp),

                    colors = profileTextFieldColors()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = {
                        expanded = false
                    }
                ) {

                    countries.forEach { item ->

                        DropdownMenuItem(
                            text = {
                                Text(item)
                            },

                            onClick = {
                                country = item
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(35.dp))

            // ---------------- SAVE BUTTON ----------------
            Button(

                onClick = {

                    if (
                        name.isBlank() ||
                        email.isBlank() ||
                        password.isBlank() ||
                        dob.isBlank()
                    ) {

                        Toast.makeText(
                            context,
                            "Fill all fields",
                            Toast.LENGTH_SHORT
                        ).show()

                        return@Button
                    }

                    isLoading = true

                    val profileId = database.push().key!!

                    val profile = UserProfile(
                        name = name,
                        email = email,
                        password = password,
                        dob = dob,
                        country = country
                    )

                    database.child(profileId)
                        .setValue(profile)
                        .addOnSuccessListener {

                            isLoading = false

                            Toast.makeText(
                                context,
                                "Profile Saved Successfully",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                        .addOnFailureListener {

                            isLoading = false

                            Toast.makeText(
                                context,
                                it.message,
                                Toast.LENGTH_LONG
                            ).show()
                        }
                },

                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),

                shape = RoundedCornerShape(14.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2563EB)
                )

            ) {

                if (isLoading) {

                    CircularProgressIndicator(
                        color = Color.White,
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.dp
                    )

                } else {

                    Text(
                        "Save Changes",
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}

// ---------------- REUSABLE FIELD ----------------
@Composable
fun ProfileField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {

    Text(
        label,
        color = Color.White,
        modifier = Modifier.fillMaxWidth(),
        fontWeight = FontWeight.SemiBold
    )

    Spacer(modifier = Modifier.height(6.dp))

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = profileTextFieldColors()
    )
}

// ---------------- TEXTFIELD COLORS ----------------
@Composable
fun profileTextFieldColors(): TextFieldColors {

    return OutlinedTextFieldDefaults.colors(

        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,

        focusedBorderColor = Color.White,
        unfocusedBorderColor = Color.White.copy(0.5f),

        focusedLabelColor = Color.White,
        unfocusedLabelColor = Color.White.copy(0.7f),

        cursorColor = Color.White
    )
}

// ---------------- PREVIEW ----------------
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ProfileScreenPreview() {

    ProfileScreen(
        rememberNavController()
    )
}