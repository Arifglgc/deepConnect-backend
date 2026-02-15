package com.deepconnect.backend.repository

import com.deepconnect.backend.model.Mood
import com.deepconnect.backend.model.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository

@Repository
interface UserRepository : JpaRepository<User, Long> {
    
    // Temel Eşleşme: Benim öğrendiğim dil, karşıdakinin ana dili OLSUN.
    // VE Benim ana dilim, karşıdakinin öğrendiği dil OLSUN.
    @Query("SELECT u FROM User u WHERE u.nativeLanguage = :learningLanguage AND u.learningLanguage = :nativeLanguage")
    fun findMatches(@Param("nativeLanguage") nativeLanguage: String, @Param("learningLanguage") learningLanguage: String): List<User>

    // Mood Filtreli Eşleşme
    @Query("SELECT u FROM User u WHERE u.nativeLanguage = :learningLanguage AND u.learningLanguage = :nativeLanguage AND u.mood = :mood")
    fun findMatchesWithMood(
        @Param("nativeLanguage") nativeLanguage: String, 
        @Param("learningLanguage") learningLanguage: String,
        @Param("mood") mood: Mood
    ): List<User>

    fun findByEmail(email: String): User?

    fun existsByEmail(email: String): Boolean
    fun existsByUsername(username: String): Boolean
}