package com.example.music

import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
}

@Preview
@Composable
fun MainPreview(){
    TopBar()
}

@Composable
fun TopBar(){
    val sGreen = 0xFF16db65
    val categories = listOf("All", "Music", "Podcasts")
    Row(modifier = Modifier
        .fillMaxWidth()
        .height(60.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image (
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = "Profile pic",
            modifier = Modifier
                .size(50.dp)
                .padding(6.dp)
        )
        categories.forEach { category ->
            Card(
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(width = 0.5.dp, color = Color(sGreen)),
                colors = CardDefaults.cardColors(
                    containerColor = Color(sGreen)
                ),
                modifier = Modifier
                    .padding(5.dp)
                    .wrapContentSize(Alignment.Center)
            ) {
                Text(
                    text = category,
                    color = Color.Black,
                    modifier = Modifier
                        .padding(vertical = 5.dp, horizontal = 10.dp),
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

data class MediaItem(
    val image:Int,
    val title:String
)

val mediaItemList = listOf(
    MediaItem(R.drawable.ar, "Abbey Road"),
    MediaItem(R.drawable.gk, "Getting Killed"),
    MediaItem(R.drawable.okt, "Oktubre"),
    MediaItem(R.drawable.brat, "Brat"),
    MediaItem(R.drawable.data_cover, "Data"),
    MediaItem(R.drawable.dsotm, "Dark Side of the Moon"),
    MediaItem(R.drawable.dtmf, "DeBÍ TiRAR MáS FOTos"),
    MediaItem(R.drawable.imdk, "Imaginal Disk")
)

