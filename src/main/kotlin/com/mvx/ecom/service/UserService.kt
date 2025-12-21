package com.mvx.ecom.service

import com.mvx.ecom.entity.User
import com.mvx.ecom.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepository) {
    fun getByEmail(email: String): User? {
        return userRepository.findOneByEmail(email)
    }

    fun findAll(): List<User> = userRepository.findAll()

    fun userById(id: Long): User? = userRepository.findById(id).orElse(null)
}