import kotlin.math.roundToInt

// =========================================================
// EJERCICIO 1: Saludo Personalizado
// Crea una función saludar() que pida el nombre y edad del
// usuario y muestre un mensaje personalizado usando String Templates.
// =========================================================
fun saludar() {
    println("--- Ejercicio 1: Saludo Personalizado ---")
    print("Ingresa tu nombre: ")
    val nombre = readLine() ?: "Desconocido"
    print("Ingresa tu edad: ")
    val edad = readLine()?.toIntOrNull() ?: 0

    println("¡Hola, $nombre! Tienes $edad años.")
    println()
}

// =========================================================
// EJERCICIO 2: Calculadora Básica
// Crea una función que pida dos números y muestre suma, resta,
// multiplicación y división (maneja división por cero).
// =========================================================
fun calculadora() {
    println("--- Ejercicio 2: Calculadora Básica ---")
    print("Ingresa el primer número: ")
    val numero1 = readLine()?.toDoubleOrNull() ?: 0.0
    print("Ingresa el segundo número: ")
    val numero2 = readLine()?.toDoubleOrNull() ?: 0.0

    val suma = numero1 + numero2
    val resta = numero1 - numero2
    val multiplicacion = numero1 * numero2
    val division = if (numero2 != 0.0) {
        (numero1 / numero2).toString()
    } else {
        "No se puede dividir entre cero"
    }

    println("Suma: $suma")
    println("Resta: $resta")
    println("Multiplicación: $multiplicacion")
    println("División: $division")
    println()
}

// =========================================================
// EJERCICIO 3: Clasificador de Edad
// Usando when, clasifica la edad en: Niño, Adolescente,
// Adulto o Adulto Mayor.
// =========================================================
fun clasificarEdad() {
    println("--- Ejercicio 3: Clasificador de Edad ---")
    print("Ingresa tu edad: ")
    val edad = readLine()?.toIntOrNull() ?: 0

    val categoria = when {
        edad < 0 -> "Edad inválida"
        edad <= 12 -> "Niño"
        edad in 13..17 -> "Adolescente"
        edad in 18..59 -> "Adulto"
        else -> "Adulto Mayor"
    }

    println("Con $edad años perteneces a la categoría: $categoria")
    println()
}

// =========================================================
// EJERCICIO 4: Contador Regresivo
// Pide un número y haz una cuenta regresiva usando while.
// =========================================================
fun contadorRegresivo() {
    println("--- Ejercicio 4: Contador Regresivo ---")
    print("Ingresa un número para la cuenta regresiva: ")
    var numero = readLine()?.toIntOrNull() ?: 0

    while (numero > 0) {
        println(numero)
        numero--
    }
    println("¡Despegue!")
    println()
}

// =========================================================
// EJERCICIO 5: Promedio de 5 Notas
// Pide 5 notas y calcula el promedio usando un bucle for.
// =========================================================
fun promedioNotas() {
    println("--- Ejercicio 5: Promedio de 5 Notas ---")
    var sumaNotas = 0.0

    for (i in 1..5) {
        print("Ingresa la nota $i: ")
        val nota = readLine()?.toDoubleOrNull() ?: 0.0
        sumaNotas += nota
    }

    val promedio = sumaNotas / 5
    println("El promedio de las 5 notas es: $promedio")
    println()
}

// =========================================================
// EJERCICIO 6: Validador de Datos (Null Safety)
// Pide nombre, edad y altura. Maneja correctamente los casos
// donde el usuario no ingrese datos usando Null Safety.
// =========================================================
fun validadorDatos() {
    println("--- Ejercicio 6: Validador de Datos (Null Safety) ---")
    print("Ingresa tu nombre (opcional): ")
    val nombre: String? = readLine()
    print("Ingresa tu edad (opcional): ")
    val edad: Int? = readLine()?.toIntOrNull()
    print("Ingresa tu altura en metros (opcional): ")
    val altura: Double? = readLine()?.toDoubleOrNull()

    val nombreFinal = nombre?.ifBlank { null } ?: "Nombre no ingresado"
    val edadFinal = edad ?: -1
    val alturaFinal = altura ?: -1.0

    println("Nombre: $nombreFinal")
    println(if (edadFinal >= 0) "Edad: $edadFinal años" else "Edad: dato no válido")
    println(if (alturaFinal >= 0) "Altura: $alturaFinal m" else "Altura: dato no válido")
    println()
}

// =========================================================
// EJERCICIO 7: Función con Parámetros por Defecto
// Crea una función imprimirDatosPersonales() que reciba
// nombre, edad y ciudad con valores por defecto.
// =========================================================
fun imprimirDatosPersonales(nombre: String = "Anónimo", edad: Int = 18, ciudad: String = "Bogotá") {
    println("--- Ejercicio 7: Función con Parámetros por Defecto ---")
    println("Nombre: $nombre | Edad: $edad | Ciudad: $ciudad")
    println()
}

// =========================================================
// EJERCICIO 8: Tabla de Multiplicar
// Pide un número y muestra su tabla de multiplicar del 1
// al 10 usando for.
// =========================================================
fun tablaMultiplicar() {
    println("--- Ejercicio 8: Tabla de Multiplicar ---")
    print("Ingresa un número para ver su tabla de multiplicar: ")
    val numero = readLine()?.toIntOrNull() ?: 0

    for (i in 1..10) {
        val resultado = numero * i
        println("$numero x $i = $resultado")
    }
    println()
}

// =========================================================
// EJERCICIO 9: Conversor de Temperatura
// Crea una función que convierta Celsius a Fahrenheit y
// viceversa según la opción del usuario.
// =========================================================
fun conversorTemperatura() {
    println("--- Ejercicio 9: Conversor de Temperatura ---")
    println("Elige una opción:")
    println("1. Celsius a Fahrenheit")
    println("2. Fahrenheit a Celsius")
    print("Opción: ")
    val opcion = readLine()?.toIntOrNull() ?: 0

    when (opcion) {
        1 -> {
            print("Ingresa la temperatura en Celsius: ")
            val celsius = readLine()?.toDoubleOrNull() ?: 0.0
            val fahrenheit = (celsius * 9 / 5) + 32
            println("$celsius °C equivalen a $fahrenheit °F")
        }
        2 -> {
            print("Ingresa la temperatura en Fahrenheit: ")
            val fahrenheit = readLine()?.toDoubleOrNull() ?: 0.0
            val celsius = (fahrenheit - 32) * 5 / 9
            println("$fahrenheit °F equivalen a $celsius °C")
        }
        else -> println("Opción no válida")
    }
    println()
}

// =========================================================
// EJERCICIO 10: Resumen Final (Integrador)
// Crea un resumen completo de la persona (nombre, edad,
// categoría, mensaje personalizado) combinando todo lo aprendido.
// =========================================================
fun resumenFinal() {
    println("--- Ejercicio 10: Resumen Final (Integrador) ---")
    print("Ingresa tu nombre: ")
    val nombre = readLine()?.ifBlank { null } ?: "Desconocido"
    print("Ingresa tu edad: ")
    val edad = readLine()?.toIntOrNull() ?: 0

    val categoria = when {
        edad <= 12 -> "Niño"
        edad in 13..17 -> "Adolescente"
        edad in 18..59 -> "Adulto"
        else -> "Adulto Mayor"
    }

    val mensaje = when (categoria) {
        "Niño" -> "¡Disfruta tu niñez, $nombre!"
        "Adolescente" -> "¡Sigue esforzándote, $nombre!"
        "Adulto" -> "¡Éxitos en tu vida profesional, $nombre!"
        else -> "¡Que sigas disfrutando la vida, $nombre!"
    }

    println("=== RESUMEN FINAL ===")
    println("Nombre: $nombre")
    println("Edad: $edad")
    println("Categoría: $categoria")
    println("Mensaje: $mensaje")
    println()
}

// =========================================================
// FUNCIÓN PRINCIPAL
// Descomenta la función del ejercicio que quieras ejecutar.
// =========================================================
fun main() {
    saludar()
    calculadora()
    clasificarEdad()
    contadorRegresivo()
    promedioNotas()
    validadorDatos()
    imprimirDatosPersonales()
    imprimirDatosPersonales(nombre = "Camila", edad = 25)
    tablaMultiplicar()
    conversorTemperatura()
    resumenFinal()
}
