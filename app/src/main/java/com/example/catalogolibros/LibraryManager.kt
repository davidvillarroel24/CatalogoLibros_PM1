package com.example.catalogolibros

import android.content.Context
import androidx.compose.foundation.interaction.HoverInteraction
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter


class LibraryManager(private val context: Context) {
    private val archivoCSV = "libreria.csv"
    var libros = mutableListOf<Book>()

    init{
        cargarLibro()
    }

    fun agregarLibro(libro:Book){
        libros.add(libro)
        guardarLibro()
    }

    fun borrarLibro(title:String): Boolean{
        val eliminado=libros.removeIf { it.title.equals(title,true) }
        if(eliminado) guardarLibro()
        return eliminado
    }

    fun editarLibro(titleAntiguo: String,newLibro: Book): Boolean{
        val index=libros.indexOfFirst { it.title.equals(titleAntiguo,true)}
        if (index>=0){
            libros[index]=newLibro
            guardarLibro()
            return true
        }
        return false
    }

    private fun guardarLibro(){
        try{
            val output= OutputStreamWriter(context.openFileOutput(archivoCSV, Context.MODE_PRIVATE))
            for (libro in libros){
                output.write("${libro.title},${libro.publisher},${libro.author},${libro.year}\n")
            }
            output.close()
        } catch (e: Exception){
            e.printStackTrace()
        }
    }

    private fun cargarLibro(){
        libros.clear()
        try{
            val input = BufferedReader(InputStreamReader(context.openFileInput(archivoCSV)))
            var line:String?
            while (input.readLine().also{line=it} != null){
                val parts=line!!.split(",")
                if (parts.size==4){
                    val title=parts[0]
                    val publisher=parts[1]
                    val author=parts[2]
                    val year=parts[3].toIntOrNull()
                    if (year !=null){
                        libros.add(Book(title,publisher,author,year))
                    }
                }
            }
            input.close()
        } catch(e: Exception){
            e.printStackTrace()
        }
    }
}