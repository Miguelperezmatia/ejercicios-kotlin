package main.kotlin

import kotlin.math.roundToInt

/*
    En “patinaje artístico” hay 10 jueces que ponen una nota entre 0 y 10. La puntuación final es la media de los datos quitando
    la mejor nota y la peor nota. Simúlese tal comportamiento dando el resultado final en milésimas (3 decimales)

    ENTRADA/SALIDA
    Nota 1: 3
    Nota 2: 5
    Nota 3: 8
    Nota 4: 9
    Nota 5: 4
    Nota 6: 5
    Nota 7: 6
    Nota 8: 7
    Nota 9: 8
    Nota 10: 6
    Puntuación: 6,125
*/

fun main(args: Array<String>)
{
    val listaNotas = mutableListOf<Int>()
    leerNotas(listaNotas)
    val notaMaxima = obtenerMejorNota(listaNotas)
    val notaMinima = obtenerPeorNota(listaNotas)
    eliminarNotas(listaNotas, notaMaxima, notaMinima)
    val media = calcularMedia(listaNotas)
    mostrarMedia(media)
}

private fun mostrarMedia(media: Double)
{
    println("Puntuacion: %.3f".format(media))
}

private fun calcularMedia(listaNotas: MutableList<Int>): Double
{
    var total = 0

    for(nota in listaNotas)
        total+= nota

    return (total.toDouble() / listaNotas.size * 1000).roundToInt() /1000.0
}

private fun eliminarNotas(listaNotas: MutableList<Int>, notaMaxima: Int, notaMinima: Int)
{
    listaNotas.remove(notaMaxima)
    listaNotas.remove(notaMinima)
}

private fun obtenerPeorNota(listaNotas: MutableList<Int>) : Int
{
    return listaNotas.min()
}

private fun obtenerMejorNota(listaNotas: MutableList<Int>) : Int
{
    return listaNotas.max()
}

private fun leerNotas(listaNotas: MutableList<Int>)
{
    var con = 1
    while(true)
    {
        print("Nota $con: ")

        try {
            val nota = readln().toInt()

            if (nota in 0..10)
            {
                listaNotas.add(nota)
                if(con == 10)
                    break

                con++
            }
            else
                throw IllegalArgumentException("Error: la nota debe ser un valor entre 0 y 10")
        } catch (e: NumberFormatException)
        {
            println("Error de tipo $e")
            println("Introduce un número entero")
        } catch (e: IllegalArgumentException)
        {
            println(e.message)
        }
    }

}
