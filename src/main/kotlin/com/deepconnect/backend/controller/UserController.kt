package com.deepconnect.backend.controller

import com.deepconnect.backend.model.User
import com.deepconnect.backend.service.UserService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/users")
class UserController(private val userService: UserService) {

    @PostMapping
    fun createUser(@RequestBody user: User): User {
        return userService.createUser(user)
    }

    @GetMapping("/{id}")
    fun getUser(@PathVariable id: Long): User {
        return userService.getUser(id)
    }

    @GetMapping("/{id}/matches")
    fun getMatches(@PathVariable id: Long): List<User> {
        return userService.findMatches(id)
    }
}
