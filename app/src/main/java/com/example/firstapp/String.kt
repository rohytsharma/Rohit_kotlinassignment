package com.example.firstapp

fun main(){
    val name : String = "Rohit Sharma"
    print("${name.length}\n")
    val len : Int = name.length
    val name2 : String = "Rohit Sharma"
    val name3 : String = "Noooo"
    val name4 : String = "    Heyaa   "
    print("${name.equals(name2)}\n")
    print("${name.equals(name3)}\n")
    print(name3.isEmpty())
    print(name.plus(name3))
    print(name.plus(200.3))
    print(name.uppercase())
    print(name.lowercase())
    print(name4.trim())
}