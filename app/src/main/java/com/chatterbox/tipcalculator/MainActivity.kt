package com.chatterbox.tipcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.chatterbox.tipcalculator.ui.theme.TipCalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TipCalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier.padding(innerPadding),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        CalculatorDisplay()
                    }
                }
            }
        }
    }
}
fun calculateTotalBill(bill: String, tipAmount: Float): Float {
    return (bill.toFloatOrNull() ?:0f) + tipAmount
}
fun calculateTotalTip(totalBill: String, tipPercentage: Float): Float {
    val totalBill = totalBill.toFloat()
    if(totalBill <= 0F || tipPercentage <= 0F) {
        return 0F
    } else {
        return (totalBill * tipPercentage) / 100
    }
}
@Composable
fun CalculatorDisplay() {
    var totalBill by remember {mutableFloatStateOf(0.0F)}
    var tipPercentage by remember {mutableFloatStateOf(0.0F)}
    var tipAmount by remember {mutableFloatStateOf(0.0F)}
    var bill by remember {mutableStateOf("0")}

    Card(modifier = Modifier.width(280.dp).height(200.dp)) {
        Box(modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "Total Bill",
                    style = MaterialTheme.typography.headlineLarge
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = "$${"%.2f".format(totalBill)}",
                    style = MaterialTheme.typography.headlineLarge
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(15.dp))

    TextField(
        value = bill,
        onValueChange = { newValue ->
            bill = newValue
            if (bill.isNotEmpty()) {
                tipAmount = calculateTotalTip(bill, tipPercentage)
                totalBill = calculateTotalBill(bill, tipAmount)
            } else {
                totalBill = 0F
            }
        }
    )

    Spacer(modifier = Modifier.height(5.dp))

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = {
                tipPercentage = 10F
                tipAmount = calculateTotalTip(bill, tipPercentage)
                totalBill = calculateTotalBill(bill, tipAmount)
            }
        ){
            Text(text = "10%")
        }

        Button(
            onClick = {
                tipPercentage = 15F
                tipAmount = calculateTotalTip(bill, tipPercentage)
                totalBill = calculateTotalBill(bill, tipAmount)
            }
        ){
            Text(text = "15%")
        }

        Button(
            onClick = {
                tipPercentage = 20F
                tipAmount = calculateTotalTip(bill, tipPercentage)
                totalBill = calculateTotalBill(bill, tipAmount)
            }
        ){
            Text(text = "20%")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TipCalculatorTheme {
        CalculatorDisplay()
    }
}