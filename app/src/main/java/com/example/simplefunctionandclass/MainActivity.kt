package com.example.simplefunctionandclass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.benchmark.traceprocessor.Row
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.simplefunctionandclass.entities.Booking
import com.example.simplefunctionandclass.ui.theme.SimpleFunctionAndClassTheme
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SimpleFunctionAndClassTheme {
                simpleForm() // Calling the simpleForm composable
            }
        }
    }
}


/* Form for data capture in one function */
@Composable
fun simpleForm() {
    /* Variables used to populate form.
    Need "remember" and mutable to update the form */
    var vol = 0
    var nameOfPerson by remember { mutableStateOf("") }
    var noOfDays by remember{ mutableStateOf("") }
    var noOfPeople by remember { mutableStateOf( "") }
    var bookingMessage by remember { mutableStateOf("") }
    /* Setting up a LazyColumn to assist with format */
    LazyColumn() {
        item{
            Spacer(Modifier.size(100.dp))
        }
        item {
            Row(Modifier.padding(20.dp)) {
                Text("Enter Name ......\t")
                TextField(
                    value = nameOfPerson, // Initial value
                    onValueChange = { nameOfPerson = it }
                )

            }
        }
        item {
            Row(Modifier.padding(20.dp)) {
                Text("Enter No of People ......\t")
                TextField(
                    value = noOfPeople,
                    onValueChange = { noOfPeople = it }
                )
            }
        }

        item {
            Row(Modifier.padding(20.dp)) {
                Text("Enter No of Days Stay ......\t")
                TextField(
                    value = noOfDays,
                    onValueChange = { noOfDays = it }
                )
            }
        }
 /*       item{
            Row{Modifier.padding(all= 20.dp)
                var sliderPosition by remember { mutableFloatStateOf(0f) }

                Text("Value for Money")
                Slider(
                    value = sliderPosition,
                    onValueChange = { sliderPosition = it },
                    colors = SliderDefaults.colors(
                        thumbColor = MaterialTheme.colorScheme.secondary,
                        activeTrackColor = MaterialTheme.colorScheme.secondary,
                        inactiveTrackColor = MaterialTheme.colorScheme.secondaryContainer,
                    ),
                    steps = 4, // There will be 15 possible values on the slider
                    valueRange = 0f..4f // The actual range of the slider
                )
                // A calculation to convert the float value to a percentage
                 vol = ((sliderPosition / 4) * 100).roundToInt()

                Text(text = "           <============> Volume $vol % <============>")


            }

        }
        item{
            Spacer(Modifier.size(20.dp))
            Text(text = "           <============> Volume $vol % <============>")

        }*/

        item {
            Spacer(Modifier.size(20.dp))
            Row(
                Modifier.padding(30.dp)
            ) {
                Button(onClick = {
                    println("Name " +nameOfPerson)
                    println("Number of Days "+noOfDays)
                    println("Number of people " +noOfPeople)
/* Creating an instance of Booking */
                    val bookOne = Booking(nameOfPerson,noOfPeople.toInt(),noOfDays.toInt())
                   /* Calling CalculateAmt function */
                    println(bookOne.CalculateAmt())
                    nameOfPerson = ""
                    noOfDays = ""
                    noOfPeople = ""
                }) {
                    Text(text = "Make Booking")
                }
            }
        }
    }
}