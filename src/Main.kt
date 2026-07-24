//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println("=== EJERCICIOS CLASE 1 ===\n")
    ejercicio1()
    ejercicio2()
    ejercicio3()
    ejercicio4()
    ejercicio5()
    ejercicio6()
    ejercicio7()
    ejercicio8()
    ejercicio9()
    ejercicio10()
    // ...
}

// ==================== EJERCICIO 1 ====================
fun ejercicio1() {
    println("--- Ejercicio 1 ---")

    println("Ingrese su nombre")
    var nombre = readln()?:"usuario"

    println("Ingrese su edad")
    var edad = readln().toInt()

    println("Bienvenido a su peor pesadilla $nombre veo que tienes $edad")

}

fun ejercicio2() {
    println("--- Ejercicio 2 ---")

    println("Ingrese el primer numero")
    var num1 = readln().toDouble()

    println("Ingrese el segundo numero")
    var num2 = readln().toDouble()

    println("Suma: ${num1 + num2}")
    println("Resta: ${num1 - num2}")
    println("Multiplicación: ${num1 * num2}")

    if (num2 !=0.0 && num1 !=0.0)  {
        println("División: ${num1 / num2}")
    } else{
        println ("División invalida")
    }

}

fun ejercicio3() {
    println("--- Ejercicio 3 ---")
    // tu código aquí
    print("Ingresa tu edad: ")
    val edad = readln().toInt()

    val categoria = when {
        edad < 0 -> "Edad inválida"
        edad <= 12 -> "Niño"
        edad <= 17 -> "Adolescente"
        edad <= 59 -> "Adulto"
        else -> "Adulto Mayor"
    }
    println("Categoría: $categoria")
}

fun ejercicio4() {
    println("--- Ejercicio 4 ---")
    print("Ingrese el numero para la cuenta regresiva: ")
    val numero = readln().toInt()

    while (numero>=0) {
        println(numero)
        numero--
    }
}

fun ejercicio5() {
    println("--- Ejercicio 5 ---")

    var suma = 0.0

    for (i in 1..5) {
        print("Ingresa la nota $i: ")
        val nota = readln().toDouble()
        suma += nota
    }

    val promedio = suma / 5

    println("El promedio es: $promedio")

}

fun ejercicio6() {

        print("Ingresa tu nombre: ")
        val nombre = readlnOrNull()

        print("Ingresa tu edad: ")
        val edad = readlnOrNull()?.toIntOrNull()

        print("Ingresa tu altura: ")
        val altura = readlnOrNull()?.toDoubleOrNull()

        println("\nDatos ingresados:")

        println("Nombre: ${nombre ?: "No ingresado"}")
        println("Edad: ${edad ?: "No ingresada"}")
        println("Altura: ${altura ?: "No ingresada"}")
}

fun ejercicio7() {
    println("--- Ejercicio 7 ---")

    fun imprimirDatosPersonales(
        nombre: String = "Samuel",
        edad: Int = 21,
        ciudad: String = "Medellín"
    ): String {
        return "Nombre: $nombre | Edad: $edad | Ciudad: $ciudad"
    }

    imprimirDatosPersonales()

}
fun ejercicio8() {
    println("--- Ejercicio 8 ---")

    print("Ingresa un número: ")
    val numero = readln().toInt()

    for (i in 1..10) {
        println("$numero x $i = ${numero * i}")
    }
}
}
fun ejercicio9() {
    println("--- Ejercicio 9 ---")
    println("1. Celsius a Fahrenheit")
    println("2. Fahrenheit a Celsius")

    print("Selecciona una opción: ")
    val opcion = readln().toInt()

    print("Ingresa la temperatura: ")
    val temperatura = readln().toDouble()

    when (opcion) {

        1 -> {
            val fahrenheit = (temperatura * 9 / 5) + 32
            println("$temperatura °C = $fahrenheit °F")
        }

        2 -> {
            val celsius = (temperatura - 32) * 5 / 9
            println("$temperatura °F = $celsius °C")
        }

        else -> println("Opción inválida.")
    }
}
fun ejercicio10() {
    println("--- Ejercicio 10 ---")
    fun resumenFinal() {

        print("Ingresa tu nombre: ")
        val nombre = readln()

        print("Ingresa tu edad: ")
        val edad = readln().toInt()

        val categoria = when {
            edad < 0 -> "Edad inválida"
            edad <= 12 -> "Niño"
            edad <= 17 -> "Adolescente"
            edad <= 59 -> "Adulto"
            else -> "Adulto Mayor"
        }

        val mensaje = when {
            categoria == "Niño" -> "Estás en una etapa de crecimiento y aprendizaje."
            categoria == "Adolescente" -> "Estás en una etapa de cambios y descubrimientos."
            categoria == "Adulto" -> "Estás en una etapa de responsabilidades y decisiones."
            categoria == "Adulto Mayor" -> "Tienes una gran experiencia de vida."
            else -> "La edad ingresada no es válida."
        }

        println("\n========== RESUMEN ==========")
        println("Nombre: $nombre")
        println("Edad: $edad")
        println("Categoría: $categoria")
        println("Mensaje: $mensaje")
}
