package com.cstp_2205_w26.practice_project

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cstp_2205_w26.practice_project.ui.theme.Practice_projectTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Practice_projectTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TeamMembersScreen()
                }
            }
        }
    }
}

@Composable
fun TeamMembersScreen() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        item {
            Text(
                text = "Our Team",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        // Add your member card here
//        item {
//            MemberCard(
//                name = "Your Name",
//                studentId = "shi-89",
//                role = "Developer",
//                imageRes = R.drawable.member_shi_89  // Your image name
//            )
//        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    Practice_projectTheme {
        TeamMembersScreen()
    }
}