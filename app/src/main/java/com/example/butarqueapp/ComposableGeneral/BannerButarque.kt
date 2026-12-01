package com.example.butarqueapp.ComposableGeneral


import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.butarqueapp.*
import com.example.butarqueapp.composables_javi.ScreenBox
import com.example.butarqueapp.composables_joel.banner
import com.example.butarqueapp.ui.theme.BoxScreenComposable


@Composable
@Preview(showBackground = true)
fun BoxScreenButarque(modifier: Modifier = Modifier){
    Box(){
        Column(modifier = Modifier.fillMaxSize()
            .verticalScroll(rememberScrollState())){
            Row(modifier = Modifier.padding(vertical = 8.dp)) {
                BoxScreenComposable()
            }

            Row(modifier = Modifier.padding(vertical = 8.dp)) {
                ScreenBox()
            }

            Row(modifier = Modifier.padding(vertical = 8.dp)) {
                banner()
            }


        }

    }
}