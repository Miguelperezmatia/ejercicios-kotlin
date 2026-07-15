package main.kotlin

/*
     Se quiere realizar el cambio de determinadas cantidades en euro a dólares. Para cada cantidad a convertir (se validará que de ser
     positiva no tenga más de 2 decimales), se introducirá el cambio de 1 euro a dólares (se validará que dicho valor sea mayor que 0).
     El usuario introducirá cantidades en euro a convertir hasta introducir un valor 0 o negativo. Se tendrán los siguientes métodos
     que serán invocados:

    • Una función que lea la cantidad en euros valida a convertir y lo devuelva.

    • Una función que lea el cambio válido y lo devuelva.

    • Una función que dada la cantidad en euro y el cambio de euro a dolar devuelva el valor en dólares truncado a dos decimales.

    • Una función que dada la cantidad de euros a convertir, el cambio de euro a dólar devuelva una cadena con el siguiente formato:

    EUROS: XXXX EURO/DOLAR: XXXX DOLARES: XXXX

    NOTA: Primero se leerán todos los datos y al final se mostrarán los cambios.
*/

fun main()
{
    var resultado = ""
    while(true)
    {
        val euros = leerEuros()

        if (euros <= 0.0)
            break

        val cambioEnDolares = leerCambio()

        val dolares = convertirEurosEnDolares(euros, cambioEnDolares)

        resultado += obtenerTexto(euros, cambioEnDolares, dolares)
    }

    print(resultado)
}

private fun obtenerTexto(euros: Double, cambio: Double, dolares: Double): String
{
    return "EUROS: $euros EURO/DOLAR: $cambio DOLARES: $dolares\n"
}

private fun convertirEurosEnDolares(euros: Double, cambioEnDolares: Double) : Double
{
    return (euros * cambioEnDolares * 100).toInt() / 100.0
}

private fun leerCambio() : Double
{
    while(true)
    {
        try {
            print("Introduce la equivalencia de 1 euro en dolares: ")
            val cambioEnDolares = readln().replace(',','.').toDouble()

            if(cambioEnDolares <= 0.0)
                throw IllegalArgumentException("Error: el cambio de 1 euro a dolares debe ser positivo")

            return cambioEnDolares

        } catch (e: NumberFormatException)
        {
            println("Error: introduce un número valido")

        } catch (e: IllegalArgumentException)
        {
            println(e.message)
        }
    }
}

private fun leerEuros() : Double
{
    while(true)
    {
        try {

            print("Introduce una cantidad de euros: ")
            val euros = readln().replace(',', '.')

            if (euros.contains('.') && euros.substringAfter(".").length > 2)
                throw IllegalArgumentException("Error: el numero de euros no puede tener más de 2 decimales")

            return euros.toDouble()

        } catch (e: NumberFormatException)
        {
            println("Error: introduce un numero valido")

        } catch (e: IllegalArgumentException)
        {
            println(e.message)
        }

    }
}
