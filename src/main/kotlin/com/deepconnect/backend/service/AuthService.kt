package com.deepconnect.backend.service

import com.deepconnect.backend.dto.AuthResponse
import com.deepconnect.backend.dto.LoginRequest
import com.deepconnect.backend.dto.RegisterRequest
import com.deepconnect.backend.model.User
import com.deepconnect.backend.repository.UserRepository
import com.deepconnect.backend.security.JwtTokenProvider
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder,
    private val authenticationManager: AuthenticationManager,
    private val tokenProvider: JwtTokenProvider
) {

    fun register(request: RegisterRequest): AuthResponse {
        if (userRepository.existsByEmail(request.email)) {
             throw RuntimeException("Email already exists")
        }

        val username = generateUniqueUsername(request.name)

        val user = User(
            username = username,
            email = request.email,
            password = passwordEncoder.encode(request.password),
            nativeLanguage = request.nativeLanguage,
            learningLanguage = request.learningLanguage
        )

        userRepository.save(user)
        
        // Kayıt sonrası otomatik login yapıp token dönelim
        return login(LoginRequest(request.email, request.password))
    }

    private fun generateUniqueUsername(name: String): String {
        val cleanName = name.replace("\\s".toRegex(), "").lowercase()
        var username = "$cleanName#${(1000..9999).random()}"
        
        while (userRepository.existsByUsername(username)) {
            username = "$cleanName#${(1000..9999).random()}"
        }
        return username
    }

    fun login(request: LoginRequest): AuthResponse {
        val authentication = authenticationManager.authenticate(
            UsernamePasswordAuthenticationToken(request.email, request.password)
        )

        SecurityContextHolder.getContext().authentication = authentication
        val token = tokenProvider.generateToken(authentication)
        
        return AuthResponse(token)
    }
}
