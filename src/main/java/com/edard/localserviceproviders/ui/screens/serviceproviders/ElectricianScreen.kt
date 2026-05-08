package com.edard.localserviceproviders.ui.screens.serviceproviders

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.edard.localserviceproviders.R
import com.google.firebase.database.*
import com.edard.localserviceproviders.ui.screens.upload.Worker

/*
-----------------------------------------
DATA MODEL
-----------------------------------------
*/


/*
-----------------------------------------
ELECTRICIAN SCREEN
-----------------------------------------
*/
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ElectricianScreen(navController: NavController) {

    val context = LocalContext.current

    // Detect Preview Mode
    val isPreview = LocalInspectionMode.current

    // List of electricians
    val electricians = remember {
        mutableStateListOf<Worker>()
    }

    // Loading state
    var isLoading by remember {
        mutableStateOf(true)
    }

    /*
    -----------------------------------------
    FIREBASE DATABASE
    -----------------------------------------
    */
    if (!isPreview) {

        LaunchedEffect(Unit) {

            val database = FirebaseDatabase
                .getInstance()
                .getReference("workers")

            database
                .orderByChild("occupation")
                .equalTo("Electrician")
                .addValueEventListener(object : ValueEventListener {

                    override fun onDataChange(snapshot: DataSnapshot) {

                        electricians.clear()

                        if (snapshot.exists()) {

                            for (snap in snapshot.children) {

                                val worker =
                                    snap.getValue(Worker::class.java)

                                worker?.let {
                                    electricians.add(it)
                                }
                            }
                        }

                        isLoading = false
                    }

                    override fun onCancelled(error: DatabaseError) {

                        isLoading = false

                        Toast.makeText(
                            context,
                            error.message,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                })
        }

    } else {

        /*
        -----------------------------------------
        PREVIEW DATA
        -----------------------------------------
        */
        electricians.add(
            Worker(
                firstName = "James",
                surname = "Otieno",
                otherNames = "Mwangi",
                email = "james@gmail.com",
                age = "32",
                experience = "6",
                phone = "0711223344",
                occupation = "Electrician"
            )
        )

        electricians.add(
            Worker(
                firstName = "Brian",
                surname = "Kamau",
                otherNames = "Maina",
                email = "brian@gmail.com",
                age = "29",
                experience = "4",
                phone = "0799887766",
                occupation = "Electrician"
            )
        )

        isLoading = false
    }

    /*
    -----------------------------------------
    UI
    -----------------------------------------
    */
    Scaffold(

        containerColor = Color.Transparent,

        topBar = {

            TopAppBar(

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xCC0F172A),
                    titleContentColor = Color.White
                ),

                navigationIcon = {

                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {

                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                },

                title = {

                    Text(
                        text = "Available Electricians",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }

    ) { paddingValues ->

        /*
        -----------------------------------------
        BACKGROUND IMAGE
        -----------------------------------------
        */
        Box(
            modifier = Modifier.fillMaxSize()
        ) {

            // Full Screen Background Image
            Image(
                painter = painterResource(id = R.drawable.electrician),
                contentDescription = "Electrician Background",
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            // Dark overlay for readability
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.45f))
            )

            /*
            -----------------------------------------
            MAIN CONTENT
            -----------------------------------------
            */
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {

                when {

                    /*
                    -----------------------------------------
                    LOADING
                    -----------------------------------------
                    */
                    isLoading -> {

                        CircularProgressIndicator(
                            modifier = Modifier.align(Alignment.Center),
                            color = Color.White
                        )
                    }

                    /*
                    -----------------------------------------
                    EMPTY STATE
                    -----------------------------------------
                    */
                    electricians.isEmpty() -> {

                        Text(
                            text = "No electricians found",
                            modifier = Modifier.align(Alignment.Center),
                            color = Color.White,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    /*
                    -----------------------------------------
                    DISPLAY ELECTRICIANS
                    -----------------------------------------
                    */
                    else -> {

                        LazyColumn(

                            modifier = Modifier.fillMaxSize(),

                            contentPadding = PaddingValues(16.dp),

                            verticalArrangement = Arrangement.spacedBy(14.dp)

                        ) {

                            items(electricians) { worker ->

                                Card(

                                    modifier = Modifier.fillMaxWidth(),

                                    colors = CardDefaults.cardColors(
                                        containerColor = Color.White.copy(alpha = 0.92f)
                                    ),

                                    elevation = CardDefaults.cardElevation(
                                        defaultElevation = 8.dp
                                    ),

                                    shape = RoundedCornerShape(22.dp)

                                ) {

                                    Column(

                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(18.dp)

                                    ) {

                                        /*
                                        FULL NAME
                                        */
                                        Text(
                                            text = "${worker.firstName} ${worker.surname}",
                                            style = MaterialTheme.typography.titleLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF0F172A)
                                        )

                                        Spacer(
                                            modifier = Modifier.height(10.dp)
                                        )

                                        /*
                                        OTHER NAMES
                                        */
                                        Text(
                                            text = "Other Names: ${worker.otherNames}"
                                        )

                                        Spacer(
                                            modifier = Modifier.height(6.dp)
                                        )

                                        /*
                                        OCCUPATION
                                        */
                                        Text(
                                            text = "Occupation: ${worker.occupation}",
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF1E3A8A)
                                        )

                                        Spacer(
                                            modifier = Modifier.height(6.dp)
                                        )

                                        /*
                                        PHONE
                                        */
                                        Text(
                                            text = "Phone: ${worker.phone}"
                                        )

                                        Spacer(
                                            modifier = Modifier.height(6.dp)
                                        )

                                        /*
                                        EMAIL
                                        */
                                        Text(
                                            text = "Email: ${worker.email}"
                                        )

                                        Spacer(
                                            modifier = Modifier.height(6.dp)
                                        )

                                        /*
                                        EXPERIENCE
                                        */
                                        Text(
                                            text = "Experience: ${worker.experience} Years"
                                        )

                                        Spacer(
                                            modifier = Modifier.height(6.dp)
                                        )

                                        /*
                                        AGE
                                        */
                                        Text(
                                            text = "Age: ${worker.age}"
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/*
-----------------------------------------
PREVIEW
-----------------------------------------
*/
@Preview(showBackground = true)
@Composable
fun ElectricianScreenPreview() {

    ElectricianScreen(
        navController = rememberNavController()
    )
}