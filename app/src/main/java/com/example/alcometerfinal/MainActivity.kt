package com.example.alcometerfinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.max

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AlcometerScreen()
        }
    }
}

@Composable
fun AlcometerScreen() {

    var weight by remember { mutableStateOf("") }
    var bottles by remember { mutableStateOf("") }
    var hours by remember { mutableStateOf("") }
    var isMale by remember { mutableStateOf(true) }
    var result by remember { mutableStateOf("0.00") }

    Column(modifier = Modifier.padding(16.dp)) {

        Text("Alcometer")

        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Weight") }
        )

        OutlinedTextField(
            value = bottles,
            onValueChange = { bottles = it },
            label = { Text("Bottles") }
        )

        OutlinedTextField(
            value = hours,
            onValueChange = { hours = it },
            label = { Text("Hours") }
        )

        Row {
            RadioButton(selected = isMale, onClick = { isMale = true })
            Text("Male")

            RadioButton(selected = !isMale, onClick = { isMale = false })
            Text("Female")
        }

        Button(onClick = {

            val w = weight.toDoubleOrNull() ?: return@Button
            val b = bottles.toIntOrNull() ?: return@Button
            val h = hours.toIntOrNull() ?: return@Button

            val litres = b * 0.33
            val grams = litres * 8 * 4.5
            val burning = w / 10
            val gramsLeft = max(0.0, grams - burning * h)

            val res = if (isMale)
                gramsLeft / (w * 0.7)
            else
                gramsLeft / (w * 0.6)

            result = "%.2f".format(res)

        }) {
            Text("Calculate")
        }

        Text("Result: $result")
    }
}