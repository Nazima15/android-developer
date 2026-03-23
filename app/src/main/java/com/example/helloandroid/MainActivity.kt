package com.example.helloandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.helloandroid.ui.theme.HelloAndroidTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HelloAndroidTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Main(innerPadding)
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String) {
    Text(text = "Hello $name!")
}
@Composable
fun CircularClickableImage() {
    Image(
        painter = painterResource(id = R.drawable.ic_launcher_foreground), // 표시할 이미지 리소스
        contentDescription = "안드로이드 이미지",
        modifier = Modifier
            .size(20.dp)
            .clip(CircleShape)
            .background(Color.Black)
            .border(1.dp, Color.Red, CircleShape)
            .clickable {
                println("이미지 클릭됨!")
            }
    )
}
@Composable
fun Main(innerPadding: PaddingValues){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Row() {
            Greeting(name="Android")
            Spacer(modifier = Modifier.width(10.dp))
            CircularClickableImage()
        }
        Buttons()
    }
}
@Composable
fun Buttons(){
    Column(){
        Button(onClick = {}){
            Text(text="Button1")
        }
        Button(onClick = {}){
            Text(text="Button2")
        }
        Button(onClick = {}){
            Text(text="Button3")
        }
        Button(onClick = {}){
            Text(text="Button4")
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    HelloAndroidTheme {
        Main(PaddingValues.Absolute(10.dp))
    }
}