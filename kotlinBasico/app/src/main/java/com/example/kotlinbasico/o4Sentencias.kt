package com.example.kotlinbasico

fun main() {
    println("Sentencias o condicionales")
    print("a: ")
    val a = readln().toInt()
    print("b: ")
    val b = readln().toInt()

    println("Sentencia if")
    if (false) {
        println("La sentencia se cumplio")
    } else {
        println("La sentencia no se cumplio")
    }

    println("sentencia if else")
    var comparacion = (a<b)

    if (comparacion) {
        println("a es menor que b")
    } else {
        println("a es mayor que b")
    }

    println("Sentencia if else if")
    if (comparacion) {
        println(comparacion)
    } else if (a==b) {
        println("no use la variable comparacion")
    } else {
        println(comparacion)
    }

    println("Sentencia when")
    print("Ingresa tu nombre para ver tu salario: ")
    val nombre = readln()

    when (nombre) {
        "Jorge" -> println("Tu salario es de 1000")
        "Maria" -> println("Tu salario es de 2000")
        "Pedro" -> println("Tu salario es de 3000")
        "Lucas" -> {
            println("Tu salario es de 4000")
            println("Eres lo peor que le pudo pasar a esta empresa")
        }
        else -> println("No se encontró tu nombre en la base de datos")
    }
}