package main.kotlin/*
    Hágase una aplicación que permita introducir el número de bebidas y bocadillos comprados (valores entre 0 y 20). Además,
    se podrá introducir el precio de cada bebida (valor entre 0.00 € y 3.00 €) y de cada bocadillo (valor entre 0.00 € y 5.00 €).

    También se podrá introducir el número de alumnos que realizaron la compra (valorentre 1 y 10). Se mostrará el total de la compra
    (con el subtotal de las bebidas y de los bocadillos) y la cantidad que debe pagar cada alumno redondeada a 2 decimales.

    ENTRADA/SALIDA
    Número de bebidas (entre 0 y 20): 3
    Número de bocadillos (entre 0 y 20): 5
    Precio de cada bebida (entre 0,00 y 3,00): 1,20
    Precio de cada bocadillo (entre 0,00 y 5,00): 2,05
    Número de alumnos (entre 1 y 10): 5

    ARTICULO    CANTIDAD    PRECIO    COSTE
    =========================================
    Bebida      3           1,20      3,60
    Bocadillo   5           2,05      10,25
    =========================================
    TOTAL 13,85
    -----------------------------------------
    Cantidad a poner por cada alumno: 2.77
*/

fun main()
{
    val numeroBebidas = leerNumero("Número de bebidas (entre 0 y 20): ")
    val numeroBocadillos = leerNumero("Número de bocadillos (entre 0 y 20): ")
    val precioBebida = leerPrecioBebida()
    val precioBocadillo = leerPrecioBocadillo()
    val numeroAlumnos = leerNumeroAlumnos()
    val costeBebida = calcularSubtotal(numeroBebidas, precioBebida)
    val costeBocadillos = calcularSubtotal(numeroBocadillos, precioBocadillo)
    val costeTotal = calcularTotal(costeBebida, costeBocadillos)
    val pagoAlumno = calcularPagoAlumno(costeTotal, numeroAlumnos)
    imprimirResultado(numeroBebidas, numeroBocadillos, precioBebida, precioBocadillo, costeBebida, costeBocadillos, costeTotal, pagoAlumno)
}

private fun calcularPagoAlumno(costeTotal: Double, numeroAlumnos: Int) : Double
{
    return costeTotal / numeroAlumnos
}

private fun calcularTotal(costeUno: Double, costeDos: Double) : Double
{
    return costeUno + costeDos
}

private fun calcularSubtotal(numero: Int, precio: Double) : Double
{
    return numero * precio
}

private fun imprimirResultado(
    numeroBebidas: Int,
    numeroBocadillos: Int,
    precioBebida: Double,
    precioBocadillo: Double,
    costeBebida: Double,
    costeBocadillo: Double,
    costeTotal: Double,
    pagoAlumno: Double
)
{
    var s = "%-11s %-11s %-9s %-7s\n".format("ARTICULO", "CANTIDAD", "PRECIO", "COSTE")
    s+=("=========================================\n")
    s += "%-11s %-11d %-9.2f %-7.2f\n".format("Bebida", numeroBebidas, precioBebida, costeBebida)
    s += "%-11s %-11d %-9.2f %-7.2f\n".format("Bocadillo", numeroBocadillos, precioBocadillo, costeBocadillo)
    s+=("=========================================\n")
    s+="TOTAL %.2f\n".format(costeTotal)
    s+="-----------------------------------------\n"
    s+="Cantidad a poner por cada alumno: %.2f".format(pagoAlumno)

    println(s)
}


private fun leerNumeroAlumnos() : Int
{
    while (true)
    {
        try
        {
            print("Número de alumnos (entre 1 y 10): ")
            val n = readln().toInt()
            if(n < 1 || n > 10)
                throw IllegalArgumentException("Error, debes introducir un número entre 1 y 10")
            println()
            return n
        } catch (e: NumberFormatException)
        {
            println("Error del tipo $e")
            println("Debes introducir un número válido")
        } catch (e: IllegalArgumentException)
        {
            println(e.message)
        }
    }
}

private fun leerPrecioBocadillo(): Double
{
    while (true)
    {
        try
        {
            print("Precio de cada bocadillo (entre 0,00 y 5,00): ")
            val p = readln().replace(',','.').toDouble()
            if(p < 0.0 || p > 5.0)
                throw IllegalArgumentException("Error, debes introducir un número entre 0.0 y 5.0")

            return p
        } catch (e: NumberFormatException)
        {
            println("Error del tipo $e")
            println("Debes introducir un número válido")
        } catch (e: IllegalArgumentException)
        {
            println(e.message)
        }
    }
}

private fun leerPrecioBebida() : Double
{
    while (true)
    {
        try
        {
            print("Precio de cada bebida (entre 0,00 y 3,00): ")
            val p = readln().replace(',','.').toDouble()
            if(p < 0.0 || p > 3.0)
                throw IllegalArgumentException("Error, debes introducir un número entre 0.0 y 3.0")

            return p
        } catch (e: NumberFormatException)
        {
            println("Error del tipo $e")
            println("Debes introducir un número válido")
        } catch (e: IllegalArgumentException)
        {
            println(e.message)
        }
    }
}


private fun leerNumero(mensaje: String): Int
{
    while (true)
    {
        try
        {
            print(mensaje)
            val n = readln().toInt()
            if(n < 0 || n > 20)
                throw IllegalArgumentException("Error, debes introducir un número entre 0 y 20")

            return n
        } catch (e: NumberFormatException)
        {
            println("Error del tipo $e")
            println("Debes introducir un número válido")
        } catch (e: IllegalArgumentException)
        {
            println(e.message)
        }
    }
}