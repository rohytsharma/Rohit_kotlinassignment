package com.example.firstapp

fun main(){
    var age = arrayListOf<Int>(5,10,15)
    print(age)

    var name = ArrayList<String>()
    name.add("Rohit")
    name.add("Sharma")
    name.add("heyaaa")
    print(name[1])
    name.removeAt(1)
    print(name)

    val mixed = arrayListOf<Any>(1,2,"hi","heyaaa")
    print(mixed)
}