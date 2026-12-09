package com.example.butarqueapp.composables_joel

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.butarqueapp.`Composables-Joel`.FichaSeccionN

@Preview(showSystemUi = true)
@Composable
fun banner() {
    Box() {
            Column(modifier = Modifier
                //.fillMaxWidth()
                .padding(horizontal = 16.dp)
                .background(Color(0xEBFFAF8F), RoundedCornerShape(16.dp))
                .padding(16.dp)) {
                imagen()
                texto("Yacimientos arqueológicos y vestigios históricos")
                boton("Mostrar")
            }
        }
    }