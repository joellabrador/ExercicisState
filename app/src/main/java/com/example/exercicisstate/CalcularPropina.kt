package com.example.exercicisstate

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CalculaPropina(modifier: Modifier = Modifier) {
    var preuMenu by remember { mutableStateOf("") }
    var propina by remember { mutableStateOf("") }
    var preuTotal by remember { mutableDoubleStateOf(0.0) }
    var showResult by remember { mutableStateOf(false) }
    var enableButton by remember { mutableStateOf(false) }
    val pattern = remember{Regex ("""^\d*\.?\d*$""")}
    Column(
        modifier.fillMaxSize(),
        Arrangement.Center,
        androidx.compose.ui.Alignment.CenterHorizontally
    ) {
        TextField(
            value = preuMenu,
            onValueChange = {
                if (it.isEmpty() || it.matches(pattern)) {
                    preuMenu = it
                    enableButton = habilitarBoto(preuMenu, propina)
                }
            },
            label = { Text("Preu del Menú") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        TextField(
            value = propina,
            onValueChange = {
                if (it.isEmpty() || it.matches(pattern)){
                    propina = it
                    enableButton = habilitarBoto(preuMenu, propina)
                }
            },
            label = { Text("Percentatge de propina")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(Modifier.height(50.dp))
        Button(onClick = {
            preuTotal = preuMenu.toDouble() + (preuMenu.toDouble() * propina.toDouble() / 100)
            showResult = true
        }, enabled = enableButton) {
            Text("Calcular preu total")
        }
        Spacer(Modifier.height(50.dp))
        if (showResult) {
            Text("Preu Total: $preuTotal", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}

fun habilitarBoto(preuMenu: String, propina: String): Boolean {
    return preuMenu.isNotEmpty() && propina.isNotEmpty()
}