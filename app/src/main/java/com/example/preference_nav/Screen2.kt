package com.example.preference_nav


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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
fun Screen2(navController: NavController){
    Top()
    Middle()
    Bottom(navController)
}

//Top Row

@Composable
fun Top(){
    Row(modifier = Modifier.fillMaxWidth()
        .padding(24.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically)
    {
        Icon(imageVector = Icons.Default.Close, contentDescription = "")

        Row(modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically)
        {
            Text("Step 1",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
                )
        }

    }

}

@Composable
fun Middle(){

    Column(modifier = Modifier.fillMaxWidth()
        .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top) {

        Spacer(Modifier.height(60.dp))

        Icon(imageVector = Icons.Default.AccountCircle, contentDescription = "",
            tint = Color(0xFFFF5722),
            modifier = Modifier
                .shadow(1.dp, shape = RoundedCornerShape(12.dp))
                .background(Color(0xFFFFE4E1))
                .padding(80.dp)
                .size(200.dp)
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text("Welcome to the \n Journey",
            style = TextStyle(lineHeight = 40.sp),
            fontSize = 38.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(24.dp))

        Text("Embark on a unique experience tailored just for you. Let's begin your transformation today.",
            style = TextStyle(lineHeight = 30.sp),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun Bottom(navController: NavController){
    Column(modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally)
    {
        //Row(modifier = Modifier.fillMaxWidth()
        //    .padding(24.dp),
        //    horizontalArrangement = Arrangement.Center,
          //  verticalAlignment = Alignment.Bottom)
        //{
            androidx.compose.material3.Button(onClick = {
                navController.navigate("Screen3")

            },
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults
                    .buttonColors(containerColor = Color(0xFFFF5722)),
                modifier = Modifier.fillMaxWidth())
            {
                Text("Get Started",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier.padding(8.dp)
                )
            }
       // }
        Spacer(Modifier.height(12.dp))

        Text("Skip for now",
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            color = Color.Gray)
    }
}