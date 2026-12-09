package com.example.butarqueapp.`Composables-Joel`

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.butarqueapp.R

@Preview(showSystemUi = true)
@Composable
fun general() {
    Box(modifier = Modifier.background(Color(0xEB91CFFF), RoundedCornerShape(16.dp))
        .fillMaxWidth()) {
        Column() {
            FichaSeccionN()
        }
    }
}
@Composable
fun FichaSeccionN() {
    var texto by rememberSaveable { mutableStateOf("") }
    var guardado by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.pordefecto),
            contentDescription = "NOMBRE DE LA PARADA",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth().height(180.dp)
        )
        Text("Parada 1 de tu ruta", style = MaterialTheme.typography.labelMedium)
        Text("NOMBRE DE LA PARADA", style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(
            value = texto,
            onValueChange = { texto = it },
            label = { Text("Tu comentario sobre esta parada") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(onClick = { guardado = texto; texto = "" }, enabled = texto.isNotBlank()) {
            Text("Guardar")
        }
        if (guardado.isNotEmpty()) Text("Guardado: $guardado")
    }
}