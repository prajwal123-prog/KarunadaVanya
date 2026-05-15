package com.example.karunadavanya.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

class AuthViewModel {

    private val auth = FirebaseAuth.getInstance()

    fun register(email: String, password: String, context: Context) {

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(context, "Fields cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    Toast.makeText(context, "Registered Successfully", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(context, it.exception?.message, Toast.LENGTH_SHORT).show()
                }
            }
    }

    fun login(email: String, password: String, context: Context, navController: NavController) {

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) {
                    Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                    navController.navigate("home")
                } else {
                    Toast.makeText(context, "Login Failed", Toast.LENGTH_SHORT).show()
                }
            }
    }

    fun checkUser(navController: NavController) {
        val user = auth.currentUser
        if (user != null) {
            navController.navigate("home")
        } else {
            navController.navigate("login")
        }
    }
}