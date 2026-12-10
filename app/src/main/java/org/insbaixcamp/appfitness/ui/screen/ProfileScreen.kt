package org.insbaixcamp.appfitness.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Calendar
import org.insbaixcamp.appfitness.ui.theme.AppFitnessTheme
import org.insbaixcamp.appfitness.R

@Composable
fun ProfileScreen(
    nom: String,
    email: String,
    dataNaixement: Long,
    genere: String,
    pes: Double,
    alçada: Int,
    objectiu: String,
    onEditar: () -> Unit
) {
    // Càlcul de l'edat a partir dels milisegons (Long)
    val edat = rememberCalcularEdat(dataNaixement)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
        ) {
            // Caixa de foto i nom
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_launcher_foreground),
                    contentDescription = "Foto de perfil",
                    modifier = Modifier
                        .size(120.dp)
                        .clip(CircleShape)
                        .background(Color.Black)
                )
                Spacer(modifier = Modifier.padding(top = 8.dp))
                Text(
                    text = nom,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = email,
                    fontSize = 16.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.padding(vertical = 12.dp))

            // Tarjeta amb les dades físiques
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp)
                ) {
                    // Caixa Edat
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Edat", fontSize = 14.sp, color = Color.Gray)
                        Text("$edat", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                    // Caixa Gènere
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Gènere", fontSize = 14.sp, color = Color.Gray)
                        Text(genere, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                    // Caixa Alçada
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Alçada", fontSize = 14.sp, color = Color.Gray)
                        Text("$alçada cm", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                    // Caixa Pes
                    Column(
                        modifier = Modifier.weight(1f),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text("Pes", fontSize = 14.sp, color = Color.Gray)
                        Text("$pes kg", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            Spacer(modifier = Modifier.padding(vertical = 12.dp))

            // Tarjeta d'Objectiu
            Text(
                text = "Objectiu",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            Card(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = objectiu,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        // Botó d'editar situat a la cantonada superior dreta
        IconButton(
            onClick = onEditar,
            modifier = Modifier.align(Alignment.TopEnd)
        ) {
            Image(
                painter = painterResource(android.R.drawable.ic_menu_edit),
                contentDescription = "Editar perfil",
                modifier = Modifier.size(32.dp)
            )
        }
    }
}

// Funció auxiliar per al càlcul de l'edat
private fun rememberCalcularEdat(dataNaixement: Long): Int {
    if (dataNaixement <= 0) return 0
    val avui = Calendar.getInstance()
    val naixement = Calendar.getInstance().apply { timeInMillis = dataNaixement }
    var edat = avui.get(Calendar.YEAR) - naixement.get(Calendar.YEAR)
    if (avui.get(Calendar.DAY_OF_YEAR) < naixement.get(Calendar.DAY_OF_YEAR)) {
        edat--
    }
    return edat
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    AppFitnessTheme {
        ProfileScreen(
            nom = "Laia Soler",
            email = "laia.soler@example.com",
            dataNaixement = 946684800000L,
            genere = "Dona",
            pes = 60.0,
            alçada = 170,
            objectiu = "Guanyar massa muscular",
            onEditar = {}
        )
    }
}