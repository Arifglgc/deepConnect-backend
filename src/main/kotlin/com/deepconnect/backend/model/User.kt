package com.deepconnect.backend.model


import jakarta.persistence.*

@Entity
@Table(name = "users") // Postgre'de 'users' adında tablo oluşturacak
data class User(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID'yi otomatik 1,2,3 diye artır
    val id: Long? = null,

    @Column(nullable = false, unique = true)
    val username: String,

    @Column(nullable = false)
    val email: String,

    @Column(nullable = false)
    var password: String = "", // Şifreli saklanacak

    val bio: String? = null,

    @Column(nullable = false)
    var nativeLanguage: String = "EN", // Varsayılan İngilizce (Değiştirilecek)

    @Column(nullable = false)
    var learningLanguage: String = "TR", // Varsayılan Türkçe

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "user_interests", joinColumns = [JoinColumn(name = "user_id")])
    @Column(name = "interest")
    var interests: Set<String> = emptySet(),

    @Enumerated(EnumType.STRING)
    var mood: Mood = Mood.JUST_BROWSING
)