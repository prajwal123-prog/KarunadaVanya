package com.example.karunadavanya.data

import com.example.karunadavanya.model.Alert
import com.google.firebase.database.FirebaseDatabase

class AlertRepository {

    private val db = FirebaseDatabase.getInstance().reference

    fun saveAlert(alert: Alert) {
        db.child("alerts").push().setValue(alert)
    }

}