package main.kotlin

import java.math.BigDecimal
import kotlin.math.roundToInt

/*
    Hágase una aplicación que permita introducir el cambio a devolver en un establecimiento (un valor entre 0.00 € y 4.99 €)
    y se muestre el cambio óptimo en monedas.

    ENTRADA/SALIDA

    Cantidad a devolver (entre 0.00 y 4.99): 3,67
    Monedas de 2 euros: 1
    Monedas de 1 euro: 1
    Monedas de 50 centimos: 1
    Monedas de 20 centimos: 0
    Monedas de 10 centimos: 1
    Monedas de 5 centimos:1
    Monedad de 2 centimos: 1
    Monedas de 1 centimo:0
*/

fun main(args: Array<String>)
{
    var importe = leerImporte()

    val monedaDosEuros = obtenerMonedasEuros(importe, 2)
    importe = actualizarImporte(importe,monedaDosEuros, 2.0)

    val monedaUnEuro = obtenerMonedasEuros(importe, 1)
    importe = actualizarImporte(importe,monedaUnEuro, 1.0)

    val monedaCincuentaCentimos = obtenerMonedasCentimos(importe,50)
    importe = actualizarImporte(importe,monedaCincuentaCentimos, 0.50)

    val monedaVeinteCentimos = obtenerMonedasCentimos(importe,20)
    importe = actualizarImporte(importe,monedaVeinteCentimos, 0.20)

    val monedaDiezCentimos = obtenerMonedasCentimos(importe,10)
    importe = actualizarImporte(importe,monedaDiezCentimos, 0.10)


    val monedaCincoCentimos = obtenerMonedasCentimos(importe,5)
    importe = actualizarImporte(importe,monedaCincoCentimos, 0.05)


    val monedaDosCentimos = obtenerMonedasCentimos(importe,2)
    importe = actualizarImporte(importe,monedaDosCentimos, 0.02)

    val monedaUnCentimo = obtenerMonedasCentimos(importe,1)

    imprimirResultado(monedaDosEuros, monedaUnEuro, monedaCincuentaCentimos, monedaVeinteCentimos, monedaDiezCentimos, monedaCincoCentimos, monedaDosCentimos, monedaUnCentimo)
}

private fun imprimirResultado(monedaDosEuros: Int,
                              monedaUnEuros: Int,
                              monedaCincuentaCentimos: Int,
                              monedaVeinteCentimos: Int, monedaDiezCentimos: Int,
                              monedaCincoCentimos: Int,
                              monedaDosCentimos: Int,
                              monedaUnCentimos: Int)
{
    println("Monedas de 2 euros: $monedaDosEuros\nMonedas de 1 euro: $monedaUnEuros\nMonedas de 50 centimos: $monedaCincuentaCentimos\nMonedas de 20 centimos: $monedaVeinteCentimos\nMonedas de 10 centimos: $monedaDiezCentimos\nMonedas de 5 centimos: $monedaCincoCentimos\nMonedas de 2 centimos: $monedaDosCentimos\nMonedas de 1 centimo: $monedaUnCentimos\n")
}

private fun obtenerMonedasCentimos(importe: Double, monedaCent: Int) : Int
{
    val m = monedaCent / 100.0

    val v = (importe * 100).roundToInt()/ monedaCent
    return v
}

fun actualizarImporte(importe: Double, cantidad: Int, tipoMoneda: Double): Double
{
    return importe - cantidad * tipoMoneda
}


fun obtenerMonedasEuros(importe: Double, moneda: Int) : Int
{
    val v = importe.toInt() / moneda
    return v
}

private fun leerImporte() : Double
{
    while (true)
    {
        try
        {
            print("Cantidad a devolver (entre 0.00 y 4.99): ")
            val v = readln().replace(',','.')

            val b = BigDecimal(v)
            if(b.scale() > 2)
                throw IllegalArgumentException("Error: el número no puede tener más de dos decimales.")

            val vd = b.toDouble()

            if(vd < 0.0 || vd > 4.99)
                throw IllegalArgumentException("Error: la cantidad debe ser entre 0.0 y 4.99.")

            return vd
        }catch (e: NumberFormatException)
        {
            println("Error del tipo $e")
            println("Introduce un número válido")
        }
        catch (e: IllegalArgumentException)
        {
            println(e.message)
        }
    }
}


