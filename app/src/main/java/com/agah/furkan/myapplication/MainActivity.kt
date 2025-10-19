package com.agah.furkan.myapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.agah.furkan.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState); // <-- VIOLATION: Redundant semicolon
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme { // <-- VIOLATION: Bad indentation
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    innerPadding
                    Greeting(
                        name = "Android",
                        // modifier = Modifier.padding(innerPadding) // <-- VIOLATION: Commented-out code
                    )

                    val unusedVar = 10 // <-- VIOLATION: Unused variable
                    if (unusedVar > 5) { // <-- VIOLATION: Magic number (5)
                        Log.d("BAD_TAG", "This log should not be here") // <-- VIOLATION: Log call
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name:String, modifier: Modifier = Modifier) { // <-- VIOLATION: Formatting (missing spaces)
    Text(
        text = "Hello $name!", // <-- VIOLATION: Hardcoded string
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android") // <-- VIOLATION: Hardcoded string
    }
}
// <-- VIOLATION: Missing final newline at end of file