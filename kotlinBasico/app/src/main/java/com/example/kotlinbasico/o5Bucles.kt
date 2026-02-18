package com.example.kotlinbasico

fun main() {
    println("Ciclos o Bucles")
    println("Ciclo for")
    for (i in 1..5)
        println("Iteración número: $i")

    val nombre = "Jorge"
    for (i in 0..nombre.length-1)
        println("La letra en la posición $i es: ${nombre[i]}")

    for (letra in nombre)
        println("La letra es: $letra")

    nombre.forEach { letra -> println("La letra es: $letra") }
    nombre.forEach { print(it) }

    println("\nCiclo while")
    var indice = 8
    while (indice  < nombre.length) {
        println("Indice: $indice = ${nombre[indice]}" )
    }

    indice = nombre.length
    do {
        indice--
        println("Indice en do while: $indice = ${nombre[indice]}" )
    } while (indice > 0)
}