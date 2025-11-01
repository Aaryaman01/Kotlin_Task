package com.example.ai37a

import androidx.compose.animation.scaleOut

fun main() {
    //in java String name = "Aaryaman"

    //in kotlin

    //mutable (we can re assign values to mutable variables)
    var name : String = "Aaryaman"
    name = "ram"
    //immutable (we cant re assign values to mutable variables)
    val age : Int = 20
    val terms : Boolean = false
    val weight : Double = 0.0
    val a : Char = 'R'
    val b : Float = 5.6451344F

    //My name is Aaryaman and age is 20
    println("My name is ${name.uppercase()} and age is $age")
    println(terms)
    println(weight)
    println(a)
    println(b)


    //type conversion
    var x : Double = 132.32
    var y : Int = x.toInt()
    var z : Byte = y.toByte()
    println(x)
    println(y)
    println(z)

    var a1 : String = "Hello world"
    var i : Int = a1.length
    var x1 : Boolean = a1.equals("Hello world")
    var username : String = " softwarica "
    println(username.trim())
    println(a1);
    println(i)
    println(a1.isEmpty())
    println(a1.lowercase())
    println(a1.uppercase())
    println(x1)
    print(a1.plus(", How are you?"));


    //array

    //ArrayList
    //we can add value only after our array is initialize
    var age1 = ArrayList<Int>()
    age1.add(1)
    age1.add(1,20)
    age1.add(5)

    //arrayListOf
    //we can add value directly in array while initialize variables.
    var age2 = arrayListOf<Int>(1,20,5)
    var name1 = arrayListOf<String>("sandis","ram","shyam")
    name1.add("hari")
    name1.add(4,"sita")

    name1.remove("shyam")
    name1.removeAt(0)

    println(name1)

    for (i in 0 .. 10){
        println(i)
    }
    for (i in 0 until 9 ){
        println(i)
    }
    for (i in 0 .. 10 step 2){
        println(i)
    }
    for (i in 10 downTo 0){
        println(i)
    }
    fun add(a : Int, b : Int) : Int {
        return(a + b)
    }
    fun add1(a : Int, b : Int) : Unit {
        print("You have entered $a and $b")
    }

}