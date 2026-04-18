package com.example.navhost

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.navhost.navigation.NavGraph
import com.example.navhost.ui.theme.NavHostTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavHostTheme {
                MainScreen()
            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api :: class)
@Composable
fun MainScreen(){
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope ()

    //Para resaltar la opcion seleccionada en el menu
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet{
                Text("Menú de Navegación",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.titleLarge)
                HorizontalDivider()

                //Opcion HOME
                NavigationDrawerItem(
                    label = {Text("Home")},
                    selected = currentRoute =="home",
                    icon = {Icon(Icons.Default.Home, contentDescription = null)},
                    onClick = {
                        navController.navigate("home"){
                            launchSingleTop = true //evita duplicar la pantalla si ya se esta en ella

                        }
                        scope.launch { drawerState.close() }
                    }
                )

                //Opcion PROFILE
                NavigationDrawerItem(
                    label = {Text("Profile")},
                    selected = currentRoute =="profile",
                    icon = {Icon(Icons.Default.Person, contentDescription = null)},
                    onClick = {
                        navController.navigate("profile"){ launchSingleTop = true}
                        scope.launch { drawerState.close() }
                    }
                )

                NavigationDrawerItem(
                    label = {Text("Settings")},
                    selected = currentRoute =="setting",
                    icon = {Icon(Icons.Default.Settings, contentDescription = null)},
                    onClick = {
                        navController.navigate("setting"){launchSingleTop = true}
                        scope.launch { drawerState.close() }
                    }
                )
            }
        }
    ) {
        //Contenido principal en la barra superior
        Scaffold(
            topBar = {
                //Solo se muestra el menu si no se esta en el login
                if (currentRoute != "login"){
                    TopAppBar(
                        title = {Text("Mi App")},
                        navigationIcon ={
                            IconButton(onClick = {scope.launch { drawerState.open() }}) {
                                Icon(Icons.Default.Menu, contentDescription = "Abrir menú")
                            }
                        }
                    )
                }
            }
        ) {
            padding ->
            Box(modifier = Modifier.padding(padding)){
                NavGraph(navController = navController)
            }
        }
    }



}


