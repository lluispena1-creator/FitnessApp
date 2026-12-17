package org.insbaixcamp.appfitness

import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EditRoad
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Scale
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.google.firebase.Firebase
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.analytics
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import org.insbaixcamp.appfitness.ui.screen.EditProfileScreen
import org.insbaixcamp.appfitness.ui.screen.ProfileScreen
import org.insbaixcamp.appfitness.ui.screen.TrainingScreen
import org.insbaixcamp.appfitness.ui.screen.WeightTrackingScreen
import org.insbaixcamp.appfitness.ui.theme.AppFitnessTheme

class MainActivity : ComponentActivity() {

    private val TAG: String = "MainActiviy"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        lateinit var analytics: FirebaseAnalytics
        lateinit var auth: FirebaseAuth

        analytics = Firebase.analytics
        // Initialize Firebase Auth
        auth = Firebase.auth

        auth.signInAnonymously()
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    // Sign in success, update UI with the signed-in user's information
                    Log.d(TAG, "signInAnonymously:success")
                    val user = auth.currentUser
                    updateUI(user)
                } else {
                    // If sign in fails, display a message to the user.
                    Log.w(TAG, "signInAnonymously:failure", task.exception)
                    Toast.makeText(
                        baseContext,
                        "Authentication failed.",
                        Toast.LENGTH_SHORT,
                    ).show()
                    updateUI(null)
                }
            }

        setContent {
            AppFitnessTheme {
                FitnessApp()
            }
        }
    }
    private fun updateUI(user: FirebaseUser?) {
        Log.d(TAG, "updateUI: ${user?.uid}")    }
}

sealed class Screen(val route: String, val title: String, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Routine : Screen("routine", "Rutina", Icons.Default.EditRoad)
    object Profile : Screen("profile", "Perfil", Icons.Default.Person)
    object Training : Screen("training", "Entrenament", Icons.Default.FitnessCenter)
    object Weight : Screen("weight", "Pes", Icons.Default.Scale)
}

@Composable
fun FitnessApp() {
    val navController = rememberNavController()
    var nom by remember { mutableStateOf("Laia Soler") }
    var email by remember { mutableStateOf("laia.soler@example.com") }
    var dataNaixement by remember { mutableStateOf(946684800000L) }
    var genere by remember { mutableStateOf("Dona") }
    var editant by remember { mutableStateOf(false) }
    var pes by remember { mutableDoubleStateOf(60.0) }
    var pesObjectiu by remember { mutableDoubleStateOf(55.0) }
    var alçada by remember { mutableIntStateOf(170) }
    var objectiu by remember { mutableStateOf("Guanyar massa muscular") }

    val items = listOf(
        Screen.Routine,
        Screen.Training,
        Screen.Weight,
        Screen.Profile
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = screen.title) },
                        label = { Text(screen.title) },
                        selected = currentRoute == screen.route,
                        onClick = {
                            if (currentRoute != screen.route) {
                                navController.navigate(screen.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Profile.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Training.route) {
                TrainingScreen()
            }
            composable(Screen.Weight.route) {
                WeightTrackingScreen(
                    pes = pes,
                    pesObjectiu = pesObjectiu,
                    alçada = alçada
                )
            }
            composable(Screen.Profile.route) {
                if (editant) {
                    EditProfileScreen(
                        nom = nom,
                        email = email,
                        dataNaixement = dataNaixement,
                        genere = genere,
                        pes = pes,
                        pesObjectiu = pesObjectiu,
                        alçada = alçada,
                        objectiu = objectiu,
                        onSave = { nomN, emailN, dataNaixementN, genereN, pesN, pesObjectiuN, alçadaN, objectiuN ->
                            nom = nomN
                            email = emailN
                            dataNaixement = dataNaixementN
                            genere = genereN
                            pes = pesN
                            pesObjectiu = pesObjectiuN
                            alçada = alçadaN
                            objectiu = objectiuN
                            editant = false
                        }
                    )
                } else {
                    ProfileScreen(
                        nom = nom,
                        email = email,
                        dataNaixement = dataNaixement,
                        genere = genere,
                        pes = pes,
                        alçada = alçada,
                        objectiu = objectiu,
                        onEditar = { editant = true }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun FitnessAppPreview() {
    AppFitnessTheme {
        FitnessApp()
    }
}
