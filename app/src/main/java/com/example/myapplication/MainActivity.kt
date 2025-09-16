package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    KotlinPracticeScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun KotlinPracticeScreen(modifier: Modifier = Modifier) {
    var animalInput by remember { mutableStateOf("") }
    var counter by remember { mutableStateOf(0) }
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Animal Image Display")
        
        // Input field for animal name
        OutlinedTextField(
            value = animalInput,
            onValueChange = { animalInput = it },
            label = { Text("Enter animal name (cat, dog, fish)") },
            placeholder = { Text("Type: cat, dog, or fish") }
        )
        
        // Combined functionality: when expression + ?.let
        // Only show image if input is not empty
        animalInput.takeIf { it.isNotBlank() }?.let { input ->
            val animalImage = when(input.lowercase()) {
                "cat" -> R.drawable.ic_launcher_foreground // Using default icon as placeholder
                "dog" -> R.drawable.ic_launcher_foreground
                "fish" -> R.drawable.ic_launcher_foreground
                else -> null
            }
            
            animalImage?.let { imageRes ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "You entered: $input")
                    Image(
                        painter = painterResource(id = imageRes),
                        contentDescription = input,
                        modifier = Modifier.size(100.dp)
                    )
                    Text(text = when(input.lowercase()) {
                        "cat" -> "🐱 Meow! I'm a cat!"
                        "dog" -> "🐶 Woof! I'm a dog!"
                        "fish" -> "🐠 Blub! I'm a fish!"
                        else -> "Unknown animal"
                    })
                }
            } ?: run {
                Text(text = "Unknown animal: $input")
            }
        }
        
        // Counter functionality
        Text(text = "Counter: $counter")
        Button(
            onClick = { 
                if (counter < 5) {
                    counter++
                }
            },
            enabled = counter < 5
        ) {
            Text(text = if (counter < 5) "Increment Counter" else "Reached Maximum")
        }
        
        if (counter >= 5) {
            Text(text = "Counter has reached maximum value of 5!")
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
fun KotlinPracticeScreenPreview() {
    MyApplicationTheme {
        KotlinPracticeScreen()
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        Greeting("Android")
    }
}