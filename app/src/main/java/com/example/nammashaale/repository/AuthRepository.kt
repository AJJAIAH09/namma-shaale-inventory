package com.example.nammashaale.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.example.nammashaale.util.Resource
import kotlinx.coroutines.tasks.await

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()

    suspend fun register(
        email: String,
        password: String
    ): Resource<FirebaseUser> {

        return try {

            val result = auth
                .createUserWithEmailAndPassword(email, password)
                .await()

            Resource.Success(result.user!!)

        } catch (e: Exception) {

            Resource.Error(e.message ?: "Registration Failed")
        }
    }

    suspend fun login(
        email: String,
        password: String
    ): Resource<FirebaseUser> {

        return try {

            val result = auth
                .signInWithEmailAndPassword(email, password)
                .await()

            Resource.Success(result.user!!)

        } catch (e: Exception) {

            Resource.Error(e.message ?: "Login Failed")
        }
    }

    fun logout() {
        auth.signOut()
    }
}