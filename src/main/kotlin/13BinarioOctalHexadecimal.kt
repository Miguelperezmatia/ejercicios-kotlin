package main.kotlin

//  Introducir un entero no negativo, y convertirlo a binario, octal y hexadecimal.


fun main()
{
    var n = leerEntero()

    var s = convertir(n, 2)
    mostrar(s, "binario")

    s = convertir(n, 8)
    mostrar(s, "octal")

    s = convertir(n,16)
    mostrar(s, "hexadecimal")

}

private fun mostrar(numero: String, base: String)
{
    println("El numero en $base es $numero")
}

private fun convertir(numero: Int, base: Int): String
{
    return numero.toString(base).uppercase()
}

private fun leerEntero(): Int
{
    while (true)
    {
        try
        {
            print("Introduce un entero no negativo: ")
            val n = readln().toInt()

            if (n < 0)
                throw IllegalArgumentException("el numero debe ser igual o mayor que 0")

            return n
        } catch (e: NumberFormatException)
        {
            println("Error: debes introducir un número")
        } catch (e: IllegalArgumentException)
        {
            println("Error: ${e.message}")
        }
    }
}
