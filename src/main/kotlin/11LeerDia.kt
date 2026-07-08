package main.kotlin

/*
    Leer una palabra que sea un día de la semana (lunes, martes, miércoles, jueves,
    viernes, sábado, domingo). La primera letra también puede ser en mayúscula.
 */


fun main()
{

    while(true)
    {
        print("Introduce un dia de la semana: ")
        val v = readln()
        if (v.matches(Regex("[Ll]unes|[Mm]artes|[Mm]i[eé]rcoles|[Jj]ueves|[Vv]iernes|[Ss][aá]bado|[Dd]omingo")))
        {
            println("Día de la semana correcto: $v")
            println("Programa finalizado")
            return
        }
        println("Error")
    }

}