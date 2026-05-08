package com.edard.localserviceproviders.ui.screens.start

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StartupScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize()
    ) { }
}


@Preview(showBackground = true)
@Composable
fun StartupScreenPreview(){
    StartupScreen(rememberNavController())




}