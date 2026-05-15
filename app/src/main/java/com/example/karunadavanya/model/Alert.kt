package com.example.karunadavanya.model

data class Alert(
    val animal: String = "",
    val location: String = "",
    val reporter: String = "",
    val timestamp: Long = System.currentTimeMillis()
)