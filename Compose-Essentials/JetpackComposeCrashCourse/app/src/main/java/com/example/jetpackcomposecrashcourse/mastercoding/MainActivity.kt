package com.example.jetpackcomposecrashcourse.mastercoding

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jetpackcomposecrashcourse.R
import com.example.jetpackcomposecrashcourse.mastercoding.ui.theme.JetpackComposeCrashCourseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposeCrashCourseTheme {
                Scaffold(modifier = Modifier.fillMaxSize().padding(60.dp)) { innerPadding ->
                    CounterApp()
//                    MyTextFiled()
//                    MyButton()
//                    Greeting(
//                        name = "Mwakanemela Kayange",
//                        modifier = Modifier.padding(innerPadding)
//                    )

//                    DisplayImage()


                }
            }
        }
    }
}

//counter app
@Composable
fun CounterApp() {

    var count by remember { mutableStateOf(0) }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Count: $count")
        Button(onClick = {count++}) {
            Text(text = "Add 1")
        }
    }
}

//TextField composable
@Composable
fun MyTextFiled(){
    var text by remember { mutableStateOf("") }

    TextField(
        value = text,
        onValueChange = {newText -> text = newText},
        label = { Text("Enter Username")  },
        placeholder = { Text("Write name") }
    )

}
//button composable
@Composable
fun MyButton() {
    Button(onClick  = {
        println("My name is Mwakanemela Kayange")
    },
        modifier = Modifier
            .padding(20.dp)
            .fillMaxWidth()
    ){
        Text(text = "Click Me!")
    }
}
//Image Composable
@Composable
fun DisplayImage() {
    Image(
        painterResource(R.drawable.mwaka),
        contentDescription = "Mwakanemela Kayange's Image",
        modifier = Modifier
            .size((200.dp))
            .padding(20.dp)
    )
}

//Text composable
@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier,
        textDecoration = TextDecoration.Underline,
        color = Color.Blue

    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JetpackComposeCrashCourseTheme {
        Greeting("Android")
    }
}