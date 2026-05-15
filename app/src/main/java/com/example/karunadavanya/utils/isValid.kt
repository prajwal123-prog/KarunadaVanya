package com.example.karunadavanya.utils

import com.example.karunadavanya.model.Alert

fun isValid(alert: Alert?): Boolean {
    if (alert == null) return false

    val sixHours = 6 * 60 * 60 * 1000L

    return System.currentTimeMillis() - alert.timestamp < sixHours
}