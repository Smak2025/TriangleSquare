package ru.kruzhok25

import kotlin.math.sqrt

fun main() {
    for (i in 1..< 4) {
        println("Треугольник $i")
        println("Введите сторону a: ")
        val a = readln().toDouble()
        println("Введите сторону b: ")
        val b = readln().toDouble()
        println("Введите сторону c: ")
        val c = readln().toDouble()

        if (checkTriangle(a, b, c)) {
            println(getSquare(a, b, c))
        } else {
            println("Некорректные значения")
        }
    }
}

fun checkTriangle(x:Double, y:Double, z:Double): Boolean{
    return (x>0 && y>0 && z>0) && (x+y)>z && (x+z)>y &&
            (y+z)>x
}

fun getSquare(a:Double, b:Double, c:Double): Double{
    val p = (a+b+c)/2
    val s = sqrt(p*(p-a)*(p-b)*(p-c))
    return s
}