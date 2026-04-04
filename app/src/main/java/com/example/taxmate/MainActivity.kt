package com.example.taxmate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taxmate.ui.theme.TaxMateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TaxMateTheme {
                HomeDashboard()
            }
        }
    }
}

@Composable
fun HomeDashboard() {

    // bill count is 0 for now, Firebase will update this later
    val billCount = 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F7FA))
            .padding(16.dp)
            .padding(top = 40.dp)
    ) {

        // App Title
        Text(
            text = "TaxMate 🧾",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2C3E50)
        )

        Text(
            text = "Your Tax Dashboard",
            fontSize = 14.sp,
            color = Color(0xFF7F8C8D),
            modifier = Modifier.padding(bottom = 24.dp)
        )

        // Deadline Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "📅 Upcoming Deadline",
                    fontSize = 13.sp,
                    color = Color(0xFF7F8C8D)
                )
                Text(
                    text = "ITR Filing – July 31",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE74C3C)
                )
            }
        }

        // Bills Count Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "🧾 Bills Uploaded This Month",
                    fontSize = 13.sp,
                    color = Color(0xFF7F8C8D)
                )
                Text(
                    text = "$billCount bills",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF2980B9)
                )
            }
        }

        // Tax Readiness Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (billCount > 0) "You're tax-ready! 👍"
                    else "Start adding bills to get ready 📂",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF27AE60)
                )
            }
        }

        // Add Bill Button
        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF2980B9)
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                text = "+ Add Bill",
                fontSize = 16.sp,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // View Bills Button
        Button(
            onClick = { },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF27AE60)
            ),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text(
                text = "📋 View Bills & Deadlines",
                fontSize = 16.sp,
                color = Color.White
            )
        }
    }
}