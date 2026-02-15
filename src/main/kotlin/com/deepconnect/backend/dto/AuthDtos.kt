package com.deepconnect.backend.dto

data class LoginRequest(val email: String, val password: String)
data class RegisterRequest(
    val name: String,
    val email: String, 
    val password: String,
    val nativeLanguage: String,
    val learningLanguage: String
)
data class AuthResponse(val token: String)
