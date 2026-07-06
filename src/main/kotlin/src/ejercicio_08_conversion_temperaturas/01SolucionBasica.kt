package ejercicio_08_conversion_temperaturas/*
    Hágase una aplicación que permita realizar conversiones de temperaturas entre grados centígrados, farenheit
    y kelvin (los resultados se muestran redondeados a dos decimales).

    ENTRADA/SALIDA

    Grados centigrados: 15,70
    Farenheit: 60,26        Kelvin: 288,85

    Grados Farenheit: 45,32
    Centigrados: 7,4        Kelvin: 280,55

    Grados Kelvin: 345,23
    Centigrados: 72,08      Farenheit: 161,74
*/

fun main()
{
    val c = "Centigrados"
    val f = "Farenheit"
    val k = "Kelvin"

    var grados = leerGrados("Grados centigrados: ")
    var gradosFarenheit = convertirCentigradosEnFarenheit(grados)
    var gradosKelvin = convertirCentigradosEnKelvin(grados)

    imprimirResultado(f, k, gradosFarenheit, gradosKelvin)

    grados = leerGrados("Grados Farenheit: ")
    var gradosCentigrados = convertirFarenheitEnCentigrados(grados)
    gradosKelvin = convertirFarenheitEnKelvin(grados)

    imprimirResultado(c, k, gradosCentigrados, gradosKelvin)

    grados = leerGrados("Grados Kelvin: ")
    gradosCentigrados = convertirKelvinEnCentigrados(grados)
    gradosFarenheit = convertirKelvinEnFarenheit(grados)

    imprimirResultado(c, f, gradosCentigrados, gradosFarenheit)
}

private fun imprimirResultado(tempUno: String, tempDos: String, gradosUno: Double, gradosDos: Double)
{
    val gradosUnoRedondeado = redondear(gradosUno)
    val gradosDosRedondeado = redondear(gradosDos)

    println("$tempUno: $gradosUnoRedondeado, $tempDos: $gradosDosRedondeado")
}

private fun redondear(grados: Double) : String
{
    return "%.2f".format(grados)
}

private fun convertirKelvinEnFarenheit(grados: Double): Double
{
    return 9 * (grados - 273.15) / 5 + 32
}

private fun convertirKelvinEnCentigrados(grados: Double): Double
{
    return grados - 273.15
}

private fun convertirFarenheitEnKelvin(grados: Double): Double
{
    return 5 * (grados - 32) / 9 + 273.15
}

private fun convertirFarenheitEnCentigrados(grados: Double) : Double
{
    return 5 * (grados - 32) / 9
}

private fun convertirCentigradosEnKelvin(grados: Double): Double
{
    return grados + 273.15
}

private fun convertirCentigradosEnFarenheit(grados: Double): Double
{
    return 9 * grados / 5 + 32
}

private fun leerGrados(mensaje: String) : Double
{
    while(true)
    {
        print(mensaje)

        try
        {
            return readln().toDouble()

        } catch (e: NumberFormatException)
        {
            println("Error de tipo $e")
            println("Debes introducir un número de grados válido")
        }
    }
}