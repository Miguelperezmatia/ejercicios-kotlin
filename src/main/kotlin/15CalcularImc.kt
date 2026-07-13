package main.kotlin
import kotlin.math.pow
import kotlin.math.round

/*
    Léanse el peso y la altura de 10 personas (se validará que el peso es un valor entre 2.00 y 120.00 y la altura entre 0.2 y 2.2).
    El peso debe tener dos decimales como máximo y la altura solo 1 decimal como tope.
    Para cada persona se obtendrá su IMC (índicede masa corporal) y su interpretación. Para ello se definirán e invocarán los
    siguientes métodos:

        • Una función sin parámetros para leer el peso y lo devuelva.
        • Una función sin parámetros para leer la altura y lo devuelva.
        • Una función que dado el peso y la altura (parámetros) obtenga el IMC.

        • Una función que dado el IMC (parámetro) devuelva la interpretación del índice de masa corporal:

         IMC                Clasificación

         <18,5               Peso insuficiente
         18,5-24,9           Normopeso
         25-26,9             Sobrepeso grado I
         27-29,9             Sobrepeso grado II (preobesidad)
         30-34,9             Obesidad de tipo I
         35-39,9             Obesidad de tipo II
         40-49,9             Obesidad de tipo III (mórbida)
         >50                 Obesidad de tipo IV (extrema)


        • Un procedimiento que dados el peso, altura, el IMC y su interpretación muestra la siguiente salida por consola:

        ************************************************
        INFORME DE INDICE DE MASA CORPORAL
        ************************************************
        PERSONA NUMERO: XX
        PESO: XXXXX
        ALTURA: XXXXX
        IMC: XXXXX
        INTERPRETACION: XXXXXXXX
        ************************************************
        (se detendrá el control durante 5 segundos)


    NOTA El índice de masa corporal se obtiene como el cociente entre el peso en kilogramos y el cuadrado de la altura en metros
    redondeado a 1 decimal
*/

fun main(args: Array<String>)
{
    for (i in 1 .. 10)
    {
        val peso = leerPeso()
        val altura = leerAltura()
        val imc = obtenerIMC(peso, altura)
        val interpretacionImc = obtenerInterpretacionImc(imc)
        mostrarInforme(peso, altura, imc, interpretacionImc, i)
    }
}

private fun mostrarInforme(peso: Double, altura: Double, imc: Double, interpretacionImc: String, posicion: Int)
{
    var s = """|************************************************
               |INFORME DE INDICE DE MASA CORPORAL
               |************************************************""".trimMargin()

    s+="\nPERSONA NUMERO: $posicion\n"
    s+="PESO: $peso\n"
    s+="ALTURA: $altura\n"
    s+="IMC: $imc\n"
    s+="INTERPRETACION: $interpretacionImc\n"
    s+="************************************************\n"

    println(s)

    Thread.sleep(5000)
}

private fun obtenerInterpretacionImc(imc: Double): String
{
    return when
    {
        imc < 18.5 -> "Peso insuficiente"
        imc < 25.0 -> "Normopeso"
        imc < 27 -> "Sobrepeso grado I"
        imc < 30.0 -> "Sobrepeso grado II (preobesidad)"
        imc < 35.0 -> "Obesidad de tipo I"
        imc < 40.0 -> "Obesidad de tipo II"
        imc < 50.0 -> "Obesidad de tipo III (mórbida)"
        else -> "Obesidad de tipo IV (extrema)"
    }
}

private fun obtenerIMC(peso: Double, altura: Double): Double
{
    val imc = peso / altura.pow(2)

    return round(imc * 10) / 10.0
}


private fun leerAltura(): Double
{
    while (true)
    {
        try {
            print("Introduce tu altura: ")
            val altura = readln().trim().replace(',', '.')

            if(altura.contains("."))
            {
                if(altura.substringAfter(".").length>1)
                    throw IllegalArgumentException("La altura no puede tener más de 1 decimal")
            }

            val a = altura.toDouble()

            if (a < 0.2 || a > 2.2)
                throw IllegalArgumentException("La altura debe ser un valor entre 0.2 y 2.2")

            return a

        } catch (_: NumberFormatException) {
            println("Debes introducir un número")
        } catch (e: IllegalArgumentException)
        {
            println(e.message)
        }
    }
}

private fun leerPeso()  : Double
{
    while (true)
    {
        try {
            print("Introduce tu peso: ")
            val peso = readln().trim().replace(',', '.')

            if(peso.contains("."))
            {
                if(peso.substringAfter(".").length>2)
                    throw IllegalArgumentException("El peso no puede tener más de 2 decimales")
            }

            val p = peso.toDouble()

            if (p < 2.00 || p > 120.00)
                throw IllegalArgumentException("El peso debe ser un valor entre 2.00 y 120.00")

            return p

        } catch (_: NumberFormatException) {
            println("Debes introducir un número")
        } catch (e: IllegalArgumentException)
        {
            println(e.message)
        }
    }
}