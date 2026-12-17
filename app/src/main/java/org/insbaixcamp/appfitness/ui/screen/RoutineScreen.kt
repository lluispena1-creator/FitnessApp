package org.insbaixcamp.appfitness.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun RoutineScreen (){
    Column(modifier = Modifier.fillMaxSize()) {
        Text("Routines", modifier = Modifier.padding())
        Button(onClick = { /*TODO*/}) {
            Text("Nova rutina")
        }
        LazyColumn() {  }
    }
}

@Preview(showBackground = true)
@Composable
fun RoutineScreenPreview(){
    RoutineScreen()
}