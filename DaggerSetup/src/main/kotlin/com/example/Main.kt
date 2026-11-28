package com.example

fun main() {
    val appComponent = DaggerAppComponent.factory().create("Zubair")
    val student = appComponent.getStudent()
    println(student.info())
}