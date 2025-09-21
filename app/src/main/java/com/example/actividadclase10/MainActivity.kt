package com.example.actividadclase10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.actividadclase10.ui.theme.ActividadClase10Theme
import vm.ProductViewModel

class MainActivity : ComponentActivity() {

    private val vm: ProductViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            ActividadClase10Theme {
                Surface {
                MainScreen(vm = vm )


                }
            }
        }
    }
}

@Composable
fun MainScreen(vm: ProductViewModel) {

    val product by vm.product.observeAsState(initial = null)
    val nameColor by vm.nameColor.observeAsState(initial = Color.Blue)


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        product?.let {
            Text(
                text = "Nombre: ${it.name}",

            )
            Text(text = "Precio: $${it.price}")
        } ?: Text("Cargando producto...")

        Button(onClick = { vm.changeProduct() }) {
            Text("Cambiar producto")
        }
    }
}


