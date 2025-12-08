package com.example.wm

import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.wm.ui.theme.WMTheme
import android.widget.Toast
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val button_1: Button = findViewById(R.id.button_1)
        button_1.setOnClickListener {
            Toast.makeText(this, "HOME", Toast.LENGTH_SHORT).show()
        }
        val button_2: Button = findViewById(R.id.button_2)
        button_2.setOnClickListener {
            Toast.makeText(this, "LIST", Toast.LENGTH_SHORT).show()
        }
        val button_4: Button = findViewById(R.id.button_4)
        button_4.setOnClickListener {
            Toast.makeText(this, "FAVORITES", Toast.LENGTH_SHORT).show()
        }
        val button_5: Button = findViewById(R.id.button_5)
        button_5.setOnClickListener {
            Toast.makeText(this, "ACCOUNT", Toast.LENGTH_SHORT).show()
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WMTheme {
        Greeting("Android")
    }
}