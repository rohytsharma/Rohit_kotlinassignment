package com.example.firstapp

//Create a Dictionary app using mapOf() function where user
//will type a word and your program should return the meaning of that word.

fun main(){
    println("Enter the word for the meaning: ")
    val word = readln()
    val dict = mapOf(
        "Hello" to "A word used to say hi or grab someone's attention.",
        "World" to "The planet we live on along with all its lands and people.",
        "Code" to "Instructions written to make a computer perform tasks.",
        "Data" to "Information collected for study, reference, or analysis.",
        "Input" to "Information or signals that are sent into a system or program.",
        "Output" to "The result produced by a system after processing input.",
        "Variable" to "A named storage that holds data which can change over time.",
        "Function" to "A reusable set of instructions that accomplishes a task.",
        "Loop" to "A programming structure that repeats actions until a condition is met.",
        "Equal" to "When two or more things are the same in value or status.",
        "Boolean" to "A type of value that can only be true or false.",
        "Integer" to "A whole number without fractions or decimals.",
        "String" to "A series of characters grouped together, like words or text.",
        "List" to "An ordered collection where items are stored in sequence.",
        "Return" to "To send a value back from a function after execution."
    )

    println("$word : ${dict[word]}")

}