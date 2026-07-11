package main.kotlin

/*
     Dada la fecha de nacimiento de una persona (ddmmaaaa) se obtiene como número de la suerte un número entre 0 y 9 que se consigue
     sumando los dígitos de su fecha de nacimiento; si el número obtenido es mayor que 9, se vuelven a sumar los digitos de dicho
     número, y así sucesivamente, hasta que el número obtenido sea menor o igual que 9.

     Por ejemplo, el número de la suerte del 25022016 sería el 9, a saber: 2+5+0+2+2+0+1+6=18 → 1+8= 9.
*/

fun main()
{
    val fecha = leerFechaNacimiento()
    var numeroSuerte = sumarDigitos(fecha)

    while(!comprobarNumeroSuerte(numeroSuerte))
        numeroSuerte=sumarDigitos(numeroSuerte)

    mostrarNumeroSuerte(numeroSuerte)
}

private fun mostrarNumeroSuerte(numero: Int)
{
    println("El numero de la suerte es $numero")
}

private fun comprobarNumeroSuerte(numero: Int) : Boolean
{
    return numero <= 9
}

private fun sumarDigitos(numero: Int) : Int
{
    val numeroCadena = numero.toString()

    var total = 0

    for(i in numeroCadena.indices)
    {
        val s = numeroCadena[i].digitToInt()
        total += s
    }

    return total
}

private fun leerFechaNacimiento() : Int
{
    while(true)
    {
        try
        {
            print("Introduce tu fecha de nacimiento en formato numerico (ddmmaaaa): ")
            val f = readln()

            if(!f.matches(Regex("[0-9]{8}")))
                throw IllegalArgumentException("Error, debes introducir exactamente 8 numeros (ddmmaaaa)")

            return f.toInt()

        } catch (e: NumberFormatException)
        {
            println("Error: debes introducir tu fecha de nacimiento en formato numerico (ddmmaaaa)")
        } catch (e: IllegalArgumentException)
        {
            println(e.message)
        }
    }
}
