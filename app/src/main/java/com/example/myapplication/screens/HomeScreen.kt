package com.example.myapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF001B4D))
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "Namma Platform",
            color = Color.Yellow,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(50.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF123D8C)
            ),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.padding(20.dp)
            ) {

                Text(
                    text = "Railway Assistance App",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    text = "• Platform Information",
                    color = Color.White,
                    fontSize = 18.sp
                )

                Text(
                    text = "• Train Coach Layout",
                    color = Color.White,
                    fontSize = 18.sp
                )

                Text(
                    text = "• Live Train Status",
                    color = Color.White,
                    fontSize = 18.sp
                )

                Text(
                    text = "• Kannada Voice Support",
                    color = Color.White,
                    fontSize = 18.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(50.dp))

        Button(
            onClick = {
                navController.navigate("details")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Yellow
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Open Train Details",
                color = Color.Black,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.navigate("status")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF7E57C2)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Live Train Status",
                color = Color.White,
                fontSize = 18.sp
            )
        }
    }
}