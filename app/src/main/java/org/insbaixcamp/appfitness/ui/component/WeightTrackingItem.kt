package org.insbaixcamp.appfitness.ui.component

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.insbaixcamp.appfitness.data.WeightTracking
import org.insbaixcamp.appfitness.ui.theme.AppFitnessTheme

@Composable
fun WeightTrackingItem(item: WeightTracking) {
    Row(Modifier.fillMaxWidth()){
        //Data de millis to dd/mm//yyyy

        Text(formatDate(item.data), modifier = Modifier.weight(1f))

        Text("${item.pes} Kg" , modifier = Modifier.weight(1f))
    }
}

@Preview(showBackground = true)
@Composable
fun WeightTrackingList() {
    var data = System.currentTimeMillis()
    var pes = 75.0
    var item: WeightTracking = WeightTracking(pes, data)
    AppFitnessTheme {
        WeightTrackingItem(item)
    }
}