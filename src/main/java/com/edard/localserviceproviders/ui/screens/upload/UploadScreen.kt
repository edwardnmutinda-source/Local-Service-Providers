package com.edard.localserviceproviders.ui.screens.upload

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavController

import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

// ---------------- FIREBASE ----------------
val db: DatabaseReference = FirebaseDatabase.getInstance().getReference("workers")

// ---------------- DATA MODEL ----------------
data class Worker(
    val firstName: String = "",
    val surname: String = "",
    val otherNames: String = "",
    val email: String = "",
    val age: String = "",
    val experience: String = "",
    val phone: String = "",
    val occupation: String = ""
)

// ---------------- INPUT FIELD ----------------
@Composable
fun InputField(
    label: String,
    value: String,
    keyboard: KeyboardType = KeyboardType.Text,
    onChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboard),
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}

// ---------------- MAIN SCREEN ----------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UploadFormScreen(navController: NavController) {

    val gradient = Brush.verticalGradient(
        listOf(Color(0xFF0F172A), Color(0xFF1E3A8A), Color(0xFF60A5FA))
    )

    // ---------------- STATE ----------------
    var firstName by remember { mutableStateOf("") }
    var surname by remember { mutableStateOf("") }
    var otherNames by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var experience by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var occupation by remember { mutableStateOf("") }

    var expanded by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    val occupations = listOf(
        "Mason", "Car Washer", "Painter", "Plumber",
        "Electrician", "Mechanic", "Carpenter", "Phone Repair"
    )

    // ---------------- VALIDATION ----------------
    fun validate(): Boolean {
        return firstName.isNotBlank() &&
                surname.isNotBlank() &&
                Patterns.EMAIL_ADDRESS.matcher(email).matches() &&
                age.toIntOrNull() != null &&
                experience.toIntOrNull() != null &&
                phone.all { it.isDigit() } && phone.length >= 10 &&
                occupation.isNotBlank()
    }

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text("Join Our Network")
                },
                navigationIcon = {
                    IconButton(onClick = {
                        navController.popBackStack()
                    }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF0F172A),
                    titleContentColor = Color.White
                )
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(gradient)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                "Join Our Network",
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ---------------- INPUT FIELDS ----------------
            InputField("First Name", firstName) { firstName = it }
            InputField("Surname", surname) { surname = it }
            InputField("Other Names", otherNames) { otherNames = it }
            InputField("Email", email, KeyboardType.Email) { email = it }
            InputField("Age", age, KeyboardType.Number) { age = it }
            InputField("Experience", experience, KeyboardType.Number) { experience = it }
            InputField("Phone Number", phone, KeyboardType.Phone) { phone = it }

            Spacer(modifier = Modifier.height(10.dp))

            // ---------------- OCCUPATION ----------------
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {

                OutlinedTextField(
                    value = occupation,
                    onValueChange = { occupation = it },
                    label = { Text("Occupation") },
                    modifier = Modifier.fillMaxWidth().menuAnchor(),
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded)
                    },
                    singleLine = true
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    occupations.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                occupation = it
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ---------------- UPLOAD BUTTON ----------------
            Button(
                onClick = {

                    if (validate()) {

                        val workerId = db.push().key!!

                        val worker = Worker(
                            firstName,
                            surname,
                            otherNames,
                            email,
                            age,
                            experience,
                            phone,
                            occupation
                        )

                        db.child(workerId)
                            .setValue(worker)
                            .addOnSuccessListener {
                                message = "Upload successful 🎉"
                            }
                            .addOnFailureListener {
                                message = "Upload failed: ${it.message}"
                            }

                    } else {
                        message = "Please fill all fields correctly!"
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF60A5FA)
                )
            ) {
                Text("Upload Now")
            }

            Spacer(modifier = Modifier.height(20.dp))

            if (message.isNotEmpty()) {
                Text(
                    message,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

// ---------------- PREVIEW ----------------
@Preview(showBackground = true)
@Composable
fun PreviewUploadForm() {
    UploadFormScreen(rememberNavController())
}