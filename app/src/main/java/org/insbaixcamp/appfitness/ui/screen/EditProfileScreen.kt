package org.insbaixcamp.appfitness.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import org.insbaixcamp.appfitness.R
import org.insbaixcamp.appfitness.ui.component.CalendariPicker
import org.insbaixcamp.appfitness.ui.component.MenuDesplegable

@Composable
fun EditProfileScreen(
    nom: String,
    email: String,
    dataNaixement: Long,
    genere: String,
    pes: Double,
    pesObjectiu: Double,
    alçada: Int,
    objectiu: String,
    onSave: (
        nom: String,
        email: String,
        dataNaixement: Long,
        genere: String,
        pes: Double,
        pesObjectiu: Double,
        alçada: Int,
        objectiu: String
    ) -> Unit
) {
    // Estats per a camps de text
    var nomNou by remember { mutableStateOf(nom) }
    var emailNou by remember { mutableStateOf(email) }
    var dataNaixementNou by remember { mutableStateOf(dataNaixement) }
    var genereNou by remember { mutableStateOf(genere) }
    var objectiuNou by remember { mutableStateOf(objectiu) }

    // Estats en String per als números (evita crashes en esborrar o escriure)
    var pesNouText by remember { mutableStateOf(pes.toString()) }
    var pesObjectiuNouText by remember { mutableStateOf(pesObjectiu.toString()) }
    var alçadaNouText by remember { mutableStateOf(alçada.toString()) }

    val opcionsGenere = listOf("Masculí", "Femení", "Prefereixo no dir-ho")

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()) // Permet fer scroll si no hi cap tot
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(R.drawable.ic_launcher_foreground),
                contentDescription = "Foto de perfil",
                modifier = Modifier
                    .size(100.dp)
                    .clip(CircleShape)
                    .background(Color.Black)
            )
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.End
            ) {
                Button(onClick = { /* TODO */ }) { Text("Canviar foto") }
                Button(onClick = { /* TODO */ }) { Text("Eliminar foto") }
            }
        }

        Text("Dades personals", modifier = Modifier.padding(vertical = 8.dp))

        OutlinedTextField(
            value = nomNou,
            onValueChange = { nomNou = it },
            label = { Text("Nom complet") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        )

        OutlinedTextField(
            value = emailNou,
            onValueChange = { emailNou = it },
            label = { Text("Email") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        )

        CalendariPicker(
            label = "Data de naixement",
            selectedDateMillis = dataNaixementNou,
            onDateSelected = { dataNaixementNou = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        )

        MenuDesplegable(
            label = "Gènere",
            opcions = opcionsGenere,
            valorSeleccionat = genereNou,
            onValorSeleccionat = { genereNou = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        )

        Text("Dades físiques i objectius", modifier = Modifier.padding(top = 16.dp, bottom = 8.dp))

        // Repartim l'espai horitzontalment amb weight(1f)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        ) {
            OutlinedTextField(
                value = alçadaNouText,
                onValueChange = { alçadaNouText = it },
                label = { Text("Alçada (cm)") },
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 4.dp)
            )
            OutlinedTextField(
                value = pesNouText,
                onValueChange = { pesNouText = it },
                label = { Text("Pes (kg)") },
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 2.dp)
            )
            OutlinedTextField(
                value = pesObjectiuNouText,
                onValueChange = { pesObjectiuNouText = it },
                label = { Text("Pes Obj.") },
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 4.dp)
            )
        }

        OutlinedTextField(
            value = objectiuNou,
            onValueChange = { objectiuNou = it },
            label = { Text("Objectiu principal") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
        )

        Button(
            onClick = {
                // Conversió segura a números amb valors per defecte si hi ha un error
                val pesDouble = pesNouText.toDoubleOrNull() ?: pes
                val pesObjDouble = pesObjectiuNouText.toDoubleOrNull() ?: pesObjectiu
                val alcadaInt = alçadaNouText.toIntOrNull() ?: alçada

                onSave(
                    nomNou,
                    emailNou,
                    dataNaixementNou,
                    genereNou,
                    pesDouble,
                    pesObjDouble,
                    alcadaInt,
                    objectiuNou
                )
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        ) {
            Text("Guardar canvis")
        }
    }
}