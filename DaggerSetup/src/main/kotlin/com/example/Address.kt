package com.example

import javax.inject.Inject

class Address @Inject constructor() {
    fun location(): String = "SZABIST Islamabad"
}