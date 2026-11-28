package com.example

import javax.inject.Inject

class Student @Inject constructor(val name: String, val address: Address) {
    fun info(): String = "$name - ${address.location()}"
}