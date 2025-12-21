package com.mvx.ecom.repository

import com.mvx.ecom.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface UserRepository : JpaRepository<User, Long> {
    fun findOneByEmail(email: String): User?
}