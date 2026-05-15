package com.example.karunadavanya.utils

import com.example.karunadavanya.model.Alert

fun isValid(alert: Alert): Boolean {
    val currentTime = System.currentTimeMillis()
    val sixHours = 6 * 60 * 60 * 1000
    return currentTime - alert.timestamp < sixHours
}