package com.example.preference_nav


import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun Screen3(navController: NavController){

    Column(modifier = Modifier.fillMaxSize()
        .padding(24.dp)) {
        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically)
        {
            Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "")
            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically) {
                Text("profile Customization",
                    fontSize = 20.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically)
        {
            Text("STEP 3 OF 4",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Text("75% Completed",
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFFF5722)
            )
        }

        Spacer(Modifier.height(12.dp))

        LinearProgressIndicator(
            progress = 0.75f,//75% progress
            modifier = Modifier.fillMaxWidth()
                .height(8.dp),
            color = Color(0xFFFF5722),
            trackColor = Color(0xFFFFE0D6)
        )

        Spacer(Modifier.height(32.dp))

        Text("Learning Frequency",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Start)

        Spacer(Modifier.height(10.dp))

        Text("How often would you like to practice your new skills?",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray
        )

        Spacer(Modifier.height(20.dp))

        //FIRST CARD

        Card(modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(1.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(2.dp, color = Color(0xFFFF5722)),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFFE4E1))
        ) {

            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.Center
                )
                {
                    Text(
                        "Daily",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Text(
                        "Build a powerful consistent habit",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                }

                RadioButton(
                    selected = true,
                    onClick = {},
                    colors = RadioButtonDefaults.colors(selectedColor = Color(0xFFFF5722))
                )

            }

        }

        Spacer(Modifier.height(10.dp))


        //Second card

        Card(modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(1.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(2.dp, color = Color.LightGray),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {

            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.Center
                )
                {
                    Text(
                        "Weekly",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Text(
                        "A balanced approach for busy schedules",
                        style = TextStyle(lineHeight = 24.sp),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                }

                RadioButton(
                    selected = false,
                    onClick = {},
                    colors = RadioButtonDefaults.colors(selectedColor = Color.LightGray)
                )

            }

        }

        Spacer(Modifier.height(10.dp))

        // third card

        Card(modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(1.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(2.dp, color = Color.LightGray),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {

            Row(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {

                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.Center
                )
                {
                    Text(
                        "Monthly",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Text(
                        "Deep dive sessions on your own time",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray
                    )
                }

                RadioButton(
                    selected = false,
                    onClick = {},
                    colors = RadioButtonDefaults.colors(selectedColor = Color.LightGray)
                )

            }

        }

        Spacer(Modifier.height(32.dp))

        HorizontalDivider(modifier = Modifier,
            thickness = 1.dp,
            color = Color.LightGray
        )

        Spacer(Modifier.height(32.dp))

        Text("Notification Preferences",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Spacer(Modifier.height(24.dp))

        Card(modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(1.dp)
            ) {
            Row(modifier = Modifier.fillMaxWidth().padding(16.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically) {
                Icon(imageVector = Icons.Default.Notifications, contentDescription = "",
                    modifier = Modifier
                        .shadow(2.dp, shape = RoundedCornerShape(6.dp))
                        .background(color = Color(0xFFFFE4E1)).
                            padding(10.dp).
                    size(30.dp),
                    tint = Color(0xFFFF5722),
                )

                Spacer(Modifier.width(10.dp))

                Column() {
                    Text("Smart Reminders",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )

                    Text("Gentle nudges to keep your streak",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Normal,
                        color = Color.Gray
                    )
                }

                Spacer(Modifier.width(10.dp))

                Row(modifier = Modifier.fillMaxWidth().padding(end = 12.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically) {
                    Switch(
                        checked = true, onCheckedChange = {},
                        modifier = Modifier.size(10.dp),

                        colors = SwitchDefaults.colors(
                            checkedTrackColor = Color(0xFFFF5722),
                            checkedThumbColor = Color.White
                        )
                    )
                }
            }
        }

        Row(modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom) {
            Button(onClick = {
                navController.navigate("Screen4")
            },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5722)),
                modifier = Modifier.fillMaxWidth())
            {
                Text("Continue to Final Step",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}