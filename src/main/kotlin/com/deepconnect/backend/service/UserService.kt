package com.deepconnect.backend.service

import com.deepconnect.backend.model.Mood
import com.deepconnect.backend.model.User
import com.deepconnect.backend.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepository) {

    fun createUser(user: User): User {
        return userRepository.save(user)
    }

    fun getUser(id: Long): User {
        return userRepository.findById(id).orElseThrow { RuntimeException("User not found") }
    }

    // Eşleşme Mantığı
    fun findMatches(userId: Long): List<User> {
        val currentUser = getUser(userId)
        
        // 1. Dil Eşleşmesi (Temel Kural)
        // Benim öğrenmek istediğim dil == Karşıdakinin ana dili
        // Benim ana dilim == Karşıdakinin öğrenmek istediği dil
        var matches = userRepository.findMatches(
            nativeLanguage = currentUser.nativeLanguage,
            learningLanguage = currentUser.learningLanguage
        )

        // 2. Mood Filtresi (Opsiyonel ama mantıklı)
        // Eğer kullanıcı "Ciddi" ise, "Sadece Bakınıyorum" diyenleri eyleyelim.
        // Şimdilik aynı Mood'da olanları önceliklendirelim veya filtreleyelim.
        // Basitlik için: Sadece aynı Mood'da olanları filtrele (Eğer Mood seçtiyse)
        if (currentUser.mood != Mood.JUST_BROWSING) {
             matches = matches.filter { it.mood == currentUser.mood }
        }

        // 3. İlgi Alanı Sıralaması (Puanlama Sistemi)
        // Ortak ilgi alanı sayısı çok olanı en üste çıkar.
        return matches.sortedByDescending { match ->
            match.interests.intersect(currentUser.interests).size
        }
    }
}
