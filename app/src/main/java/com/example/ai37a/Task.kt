package com.example.ai37a

//Create a a Dictionary app using mapOf() function where user will type a word and your program should return the meaning of that word.
fun main(){
    val meaning = mapOf(
        "happiness" to "the state of being happy.",
        "sadness" to "the condition or quality of being sad.",
        "motivation" to "the inner drive that propels individuals to act toward a goal.",
        "excitement" to "a feeling of great enthusiasm and eagerness."
    )
    println("Enter the word to find its meaning: ")
    val input : String = readln().lowercase()
    println(meaning[input])
}