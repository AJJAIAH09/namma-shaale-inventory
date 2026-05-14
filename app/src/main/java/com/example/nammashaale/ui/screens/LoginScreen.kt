package com.example.nammashaale.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.google.firebase.auth.FirebaseAuth
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextFieldDefaults

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit,
    onRegisterClick: () -> Unit
) {

    var email by remember {
        mutableStateOf("")
    }

    var password by remember {
        mutableStateOf("")
    }

    var message by remember {
        mutableStateOf("")
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {

            Text(
                text = "Login",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(

                value = email,

                onValueChange = {
                    email = it
                },

                label = {
                    Text(
                        text = "Email",
                        color = MaterialTheme.colorScheme.onSurface
                    )
                },

                textStyle = LocalTextStyle.current.copy(
                    color = MaterialTheme.colorScheme.onSurface
                ),

                colors = OutlinedTextFieldDefaults.colors(

                    focusedTextColor =
                        MaterialTheme.colorScheme.onSurface,

                    unfocusedTextColor =
                        MaterialTheme.colorScheme.onSurface,

                    focusedLabelColor =
                        MaterialTheme.colorScheme.onSurface,

                    unfocusedLabelColor =
                        MaterialTheme.colorScheme.onSurface
                ),

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(

                value = password,

                onValueChange = {
                    password = it
                },

                label = {
                    Text("Password")
                },
                visualTransformation = PasswordVisualTransformation(),

                colors = OutlinedTextFieldDefaults.colors(

                    focusedTextColor = MaterialTheme.colorScheme.onSurface,

                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,

                    cursorColor = MaterialTheme.colorScheme.primary,

                    focusedLabelColor = MaterialTheme.colorScheme.primary
                ),

                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {

                    FirebaseAuth.getInstance()
                        .signInWithEmailAndPassword(
                            email,
                            password
                        )

                        .addOnSuccessListener {

                            onLoginSuccess()
                        }

                        .addOnFailureListener {

                            message =
                                it.message ?: "Login Failed"
                        }
                },
                modifier = Modifier.fillMaxWidth()
            ) {

                Text("Login")
            }

            Spacer(modifier = Modifier.height(15.dp))

            TextButton(
                onClick = {
                    onRegisterClick()
                }
            ) {

                Text("Create New Account")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(message)
        }
    }
}