package com.example.sesion4_compumovil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.math.log
import android.util.Log
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.TopAppBarColors
import androidx.compose.ui.graphics.Color
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ElevatedCard
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.example.sesion4_compumovil.Navigation.navigation
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import com.example.sesion4_compumovil.Navigation.AppScreens


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            navigation()
        }
    }
}

@Composable
fun Home(navController: NavController) {
    val context = LocalContext.current
    Scaffold(
        topBar = {MyTopBar()},
        floatingActionButton =
            {
                FloatingActionButton(
                    onClick = {Toast.makeText(context, "Hola mundo", Toast.LENGTH_LONG).show()
                        navController.navigate(AppScreens.SecondScreen.name)
                    }
                )  { Text("T")
                }
            }
    ) { p: PaddingValues->
        Column(modifier = Modifier.padding(paddingValues = p).fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
            content = {
                Button(onClick = {}) {Text("Click me") }
                Text("Hello World")
            })
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyTopBar(){
    TopAppBar(
        title = {Text("Myapp")},
        navigationIcon = { IconButton(onClick = {
            Log.i("TAG", "Navigation Icon Pressed")
        }){
            Icon(Icons.AutoMirrored.Default.ArrowBack, contentDescription = "Back Button") }
        },
        colors = TopAppBarColors(
            containerColor = Color.Blue,
            scrolledContainerColor = Color.Black,
            navigationIconContentColor = Color.Magenta,
            titleContentColor = Color.White,
            actionIconContentColor = Color.Green
        ),
        actions = {
            IconButton(onClick = {}) {Icon (Icons.Default.Home, contentDescription = " ")}
        }
    )
}
@Composable
fun SecondScreen(navController: NavController) {
    val list = Array<String>(200) { if (it % 2 == 0) "Hello" else "World" }
    LazyColumn(modifier = Modifier.fillMaxSize(),) {
        items(list){item ->
            ElevatedCard(modifier = Modifier.fillMaxWidth().padding(5.dp).height(50.dp)) {
                Text(item)
            }
        }


    }
}