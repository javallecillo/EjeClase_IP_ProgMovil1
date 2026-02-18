package com.example.kotlinbasico

fun main() {
    //boleanos
    val soyPatepluma = true

    println("Soy patepluma? $soyPatepluma")

    println("Números Enteros")
    var entero: Int = 120
    println("Valor entero: $entero")

    println("Números largos")
    val milisegundos: Long = 21_432_765_876L
    println("Valor milisegundos: $milisegundos")

    println("Números decimales")
    val pi: Float = 3.1416F
    println("Valor pi: $pi")

    println("Cadena de caracteres")
    val nombre: String = "Jorge"
    println("Valor de la variable nombre: $nombre")
    val casoEspecial: String = "Esto es un caso especial\nCon salto de línea"
    println(casoEspecial)

    println("Concatenacion")
    print("Ingresa tu nombre completo:")
    val nombreCompleto = readln()
    println("Hola $nombreCompleto")
    println("Hola " + nombreCompleto)

    println("Nullabilidad")
    var sobreNombre: String?=null
    sobreNombre = "Macaco"
    println("La longitud de la variable sobrenombre es: ${sobreNombre!!.length}")
    sobreNombre = null
    println("La longitud de la variable sobrenombre es: ${sobreNombre?.length}")


}