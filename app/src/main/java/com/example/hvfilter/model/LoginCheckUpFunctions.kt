package com.example.hvfilter.model

private val pairedListOfUserPassword = listOf("enel@2026" to "company", "admin@2026" to "mapping", "user@2026" to "locate")

fun isLoginValid(user: String, password: String): Boolean{
    return pairedListOfUserPassword.any { it.first == user && it.second == password }
}