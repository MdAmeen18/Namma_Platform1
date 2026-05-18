
package com.example.myapplication.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun TrainDetailsScreen(navController: NavController) {

    var station by remember { mutableStateOf("Bengaluru") }
    var train by remember { mutableStateOf("Shatabdi Express") }

    val platform = when (train) {
        "Shatabdi Express" -> "Platform 2"
        "Rajdhani Express" -> "Platform 5"
        "Mysuru Express" -> "Platform 1"
        else -> "Platform --"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF001B4D))
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Train Details",
            color = Color.Yellow,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(30.dp))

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
                    text = "Station : $station",
                    color = Color.White,
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "Train : $train",
                    color = Color.White,
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = platform,
                    color = Color.Green,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            CoachBox("ENGINE")
            CoachBox("GEN")
            CoachBox("S1")
            CoachBox("S2")
            CoachBox("LADIES")
        }

        Spacer(modifier = Modifier.height(50.dp))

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
                text = "Go To Live Status",
                color = Color.White,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                navController.navigate("home")
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Yellow
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = "Back To Home",
                color = Color.Black,
                fontSize = 18.sp
            )
        }
    }
}

@Composable
fun CoachBox(name: String) {

    Box(
        modifier = Modifier
            .background(
                Color.Yellow,
                RoundedCornerShape(12.dp)
            )
            .padding(18.dp),

        contentAlignment = Alignment.Center
    ) {

        Text(
            text = name,
            color = Color.Black,
            fontWeight = FontWeight.Bold
        )
    }
}