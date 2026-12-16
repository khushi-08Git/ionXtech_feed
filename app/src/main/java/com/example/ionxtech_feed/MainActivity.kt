package com.example.ionxtech_feed

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.ionxtech_feed.data.model.Post
import com.example.ionxtech_feed.data.model.Reactions
import com.example.ionxtech_feed.ui.components.PostCard
import com.example.ionxtech_feed.ui.screens.HomeScreen
import com.example.ionxtech_feed.ui.theme.DailyFeedTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DailyFeedTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    HomeScreen()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PostCardPreview() {
    DailyFeedTheme {
        PostCard(
            post = Post(
                id = 1,
                title = "His mother had always taught him to live with kindness",
                body = "His mother had always taught him not to ever think of himself as better than others. He had tried to live by this motto every day.",
                tags = listOf("history", "english", "life"),
                reactions = Reactions(likes = 192, dislikes = 5),
                views = 305,
            )
        )
    }
}
