package com.deepconnect.backend.security

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.core.Authentication
import org.springframework.stereotype.Component
import java.util.*
import javax.crypto.SecretKey

@Component
class JwtTokenProvider {

    // Gerçek hayatta bunu application.properties'den almalısın!
    // Şimdilik test için güvenli bir key üretiyoruz.
    private val jwtSecret: SecretKey = Keys.secretKeyFor(SignatureAlgorithm.HS512)

    private val jwtExpirationInMs = 604800000 // 1 Hafta

    fun generateToken(authentication: Authentication): String {
        val now = Date()
        val expiryDate = Date(now.time + jwtExpirationInMs)

        return Jwts.builder()
            .setSubject(authentication.name)
            .setIssuedAt(Date())
            .setExpiration(expiryDate)
            .signWith(jwtSecret)
            .compact()
    }

    fun getUsernameFromJWT(token: String): String {
        val claims = Jwts.parserBuilder()
            .setSigningKey(jwtSecret)
            .build()
            .parseClaimsJws(token)
            .body

        return claims.subject
    }

    fun validateToken(authToken: String): Boolean {
        try {
            Jwts.parserBuilder().setSigningKey(jwtSecret).build().parseClaimsJws(authToken)
            return true
        } catch (ex: Exception) {
            // Loglama yapılabilir
        }
        return false
    }
}
