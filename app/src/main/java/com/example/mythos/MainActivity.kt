package com.example.kotlinapp

import android.media.Image
import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.sharp.Notifications
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonColors
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mythos.R

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val user = User(name = "Alex")
            var balance = 0
            var stateBalance by remember { mutableIntStateOf(0) }

            MaterialTheme(
                colorScheme = MaterialTheme.colorScheme.copy(
                    primary = Color.Black,

                    )
            ) {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                        .background(color = Color.Black),
                    bottomBar = {
                        Box (
                            modifier = Modifier
                                .background(color = Color.LightGray)
                                .fillMaxWidth()
                                .height(height = 75.dp)
                                .border(width = 0.dp,
                                    color = Color.Transparent,
                                    shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
                                )
                        )
                        {
                            Row (
                                horizontalArrangement = Arrangement.SpaceAround,
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                IconBox(Icons.Default.Home, "Home")
                                IconBox(Icons.Default.Favorite, "Favourite")
                                IconBox(Icons.Default.Info, "Info")
                                IconBox(Icons.Default.Notifications, "Notifications")
                            }
                        }
                    },
                    topBar = { TopAppBar(
                        title = {
                            Row (horizontalArrangement = Arrangement.spacedBy(19.dp)){
                                Image(painter = painterResource(R.drawable.whatsapp_image_2025_09_17_at_01_10_21), contentDescription = "",


                                    modifier = Modifier.size(30.dp)
//                                       .border(width = 1.dp, color = Color.Black, shape = CircleShape)
                                        .clip(CircleShape)
                                    ,
                                    contentScale = ContentScale.Crop
                                )
//                               Spacer()
                                Text("Hi Alex", color = Color.Black)
                            }
                        },

                        actions = {
                            IconButton(onClick = {}, colors = IconButtonDefaults.iconButtonColors() ){

                                Icon(
                                    imageVector = Icons.Default.Notifications,
                                    contentDescription = "Home Icon",
                                    tint = Color.Gray // Optional: Apply a tint color
                                )

                            } }) }
                )  {
                        innerPadding -> Column(
                    modifier = Modifier.padding(innerPadding)
                ) {
                    Box (
                        modifier =  Modifier.fillMaxWidth()
                            .height(height = 150.dp)
                            .padding(all = 16.dp)
                            .background(color = Color.LightGray, shape = RoundedCornerShape(size = 20.dp))

                    ){
                        Column(
                            modifier = Modifier.padding(all = 16.dp)
                        ) {
                            Text("Total Balance $balance $stateBalance", color =  Color.Black)
                            Text("\$" + user.balance.toString(), color = Color.Black, fontSize = 30.sp)
                        }
                    }
                    Box(
                        modifier =  Modifier.fillMaxWidth()
                            .height(height = 150.dp)
                            .padding(all = 16.dp)
                            .background(color = Color.Transparent, shape = RoundedCornerShape(size = 20.dp))

                    ){
                        Row(
                            modifier = Modifier.padding(all = 16.dp).fillMaxSize(),
                            horizontalArrangement = Arrangement.SpaceAround,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Box {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Add,
                                        contentDescription = "Add",
                                        modifier = Modifier.size(width = 32.dp, height = 32.dp)
                                            .clickable(onClick = {
                                                stateBalance++
                                                balance++
                                            }),
                                        tint = Color.Black // Optional: Apply a tint color
                                    )
                                    Text("Add", fontSize = 15.sp)
                                }
                            }
                            IconBox(Icons.Default.ArrowForward, "Send")
                            IconBox(Icons.Default.AccountBox, "Bill")
                        }
                    }
                    Box{}

                }
                }
            }
        }
    }

    @Composable
    private fun IconBox(icons : ImageVector, title: String) {
        Box {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = icons,
                    contentDescription = title,
                    modifier = Modifier.size(width = 32.dp, height = 32.dp).clickable(onClick = {

                    }),
                    tint = Color.Black // Optional: Apply a tint color
                )
                Text(title, fontSize = 15.sp)
            }
        }
    }
}





data class User(var name: String = ""){
    var email: String = ""
    var profilePicture: String = ""
    var balance: Double = 1200000.0
}