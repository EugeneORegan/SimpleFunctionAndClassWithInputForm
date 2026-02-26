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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.simplefunctionandclass.entities.Booking
import com.example.simplefunctionandclass.ui.theme.SimpleFunctionAndClassTheme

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
    var nameOfPerson by remember { mutableStateOf("") }
    var noOfDays by remember { mutableStateOf("") }
    var noOfPeople by remember { mutableStateOf("") }
    var bookingMessage by remember { mutableStateOf("") }
    LazyColumn() {
        item {
            Spacer(Modifier.size(100.dp))
        }
        item {
            Row(Modifier.padding(20.dp)) {
                Text("Enter Name ......\t")
                TextField(
                    value = nameOfPerson,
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

        item {
            Spacer(Modifier.size(20.dp))
            Row(
                Modifier.padding(30.dp)
            ) {
                Button(onClick = {
                    bookingMessage = " ...."
                    println("Name " + nameOfPerson)
                    println("Number of Days " + noOfDays)
                    println("Number of people " + noOfPeople)
                    val bookOne = Booking(nameOfPerson, noOfPeople.toInt(), noOfDays.toInt())
                    println(bookOne.CalculateAmt())
                    bookingMessage =  bookingMessage + nameOfPerson + " ...."+noOfDays
                    nameOfPerson = ""
                    noOfDays = ""
                    noOfPeople = ""
                }) {
                    Text(text = "Make Booking")
                }
            }
        }
        item{
            Text(text = bookingMessage)
        }
    }
}