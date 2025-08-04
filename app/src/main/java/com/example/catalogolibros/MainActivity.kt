package com.example.catalogolibros

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.materialIcon
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlin.toString

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LibreriaVista()
        }
    }
}


@Preview(showBackground = true)
@Composable
fun LibreriaVista(){
    val context = LocalContext.current
    val libreria=remember { LibraryManager(context) }

    var title by remember {mutableStateOf("")}
    var publisher by remember {mutableStateOf("")}
    var author by remember {mutableStateOf("")}
    var year by remember {mutableStateOf("")}

    var libros by remember {mutableStateOf(libreria.libros.toList())}

    fun actualizarLista(){
        libros=libreria.libros.toList()
    }

    Column(
        modifier=Modifier
            .padding(16.dp)
            .fillMaxSize(),
        verticalArrangement= Arrangement.spacedBy(16.dp),
        horizontalAlignment= Alignment.CenterHorizontally
    ){
        TextField(
            value=title,
            onValueChange = {title=it},
            label={Text("Título")},
            placeholder={Text("Título del libro:")},
            //keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier=Modifier.fillMaxWidth()
        )

        TextField(
            value=publisher,
            onValueChange = {publisher=it},
            label={Text("Editorial")},
            placeholder = {Text("Ingresar la Editorial:")},
            //keyboardOptions = KeyboardOptions(keyboardType =  KeyboardType.Number),
            modifier=Modifier.fillMaxWidth()
        )

        TextField(
            value=author,
            onValueChange = {author = it},
            label={Text("Autor")},
            placeholder={Text("Autor del libro:")},
            //keyboardOptions= KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier=Modifier.fillMaxWidth()
        )

        TextField(
            value=year,
            onValueChange={year=it},
            label={Text("Año")},
            placeholder={Text("Año de publicación")},
            keyboardOptions= KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier=Modifier.fillMaxWidth()
        )

        Button(onClick = {
            if (title.isNotBlank() && publisher.isNotBlank() && author.isNotBlank() && year.isNotBlank()){
                libreria.agregarLibro(Book(title,publisher,author,year.toInt()))
                title=""
                publisher=""
                author=""
                year=""
                actualizarLista()
            }
        }){
            Text("Guardar")
        }

        HorizontalDivider(thickness = 2.dp,color=Color.Black)

        Text("Catalogo de Libros")

        LazyColumn (modifier=Modifier.fillMaxSize()){
            items(libros){libro ->
                Column(
                    modifier=Modifier
                        .fillMaxWidth()
                        .background(Color.LightGray)
                        .padding(8.dp)
                ){
                    Text(text=libro.title,style= MaterialTheme.typography.titleMedium)
                    Text(text="Editorial:${libro.publisher} - Autor:${libro.author} - Año:${libro.year}")
                    //Text(text="${producto.price}")
                    //Text(text="${producto.stock}")

                    Row{
                        IconButton(onClick = {
                            title=libro.title
                            publisher=libro.publisher
                            author=libro.author
                            year=libro.year.toString()
                            libreria.borrarLibro(libro.title)
                            actualizarLista()
                        }) {
                            Icon(
                                painter=painterResource(id=R.drawable.baseline_mode_edit_24),
                                contentDescription = "Editar"
                            )
                        }

                        IconButton(onClick = {
                            libreria.borrarLibro(libro.title)
                            actualizarLista()
                        }) {
                            Icon(
                                painter=painterResource(id=R.drawable.baseline_delete_24),
                                contentDescription = "Eliminar"
                            )
                        }

                    }
                    HorizontalDivider(modifier= Modifier.padding(vertical = 4.dp),thickness=2.dp,color=Color.Black)
                }
            }
        }
    }
}