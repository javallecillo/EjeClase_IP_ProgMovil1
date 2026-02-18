package com.example.kotlinbasico

import android.media.MediaSession2Service

fun main() {
    println("Operador Elvis")

    var version: Int? = 3
    println("La version actual es: $version")

    version = null
    println("La version actual es: $version")

    println("La version actual es: ${version?:-1}")

    println("Operadores Aritmeticos")
    print("Ingresa el primer número: ")
    val num2 = readln().toInt()
    print("Ingresa el segundo número: ")
    val num1 = readln().toInt()
    println("La suma total es: ${num1+num2}")

    println("Operadores de incremento")
    var x: Int = 10
    var xInc = ++x
    var xDec = x--

    println(xInc)
    println(xDec)

    println("Operadores de igualdad")
    var esIgual: Boolean = (3==3)
    println(esIgual)

    var noEsIgual: Boolean = (3!=2)
    println(noEsIgual)

    println("Operadores Logicos")
    val valorO=(1==1) || (2==3)
    println("El resultado de la operación OR es: $valorO")

    val valorY=(1==1) && (2==3)
    println("El resultado de la operación AND es: $valorY")

    val MenorIgualque = (1<=2)
    println("El resultado de la operación menor o igual que es: $MenorIgualque")

    val MayorIgualque = (1>=2)
    println("El resultado de la operación mayor o igual que es: $MayorIgualque")

    val Mayorque = (1>2)
    println("El resultado de la operación mayor que es: $Mayorque")

    val Menorque = (1<2)
    println("El resultado de la operación menor que es: $Menorque")
}