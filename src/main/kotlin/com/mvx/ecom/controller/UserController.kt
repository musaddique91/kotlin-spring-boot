package com.mvx.ecom.controller

import com.mvx.ecom.entity.User
import com.mvx.ecom.service.UserService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping(value = ["users"])
class UserController(private val userService: UserService) {

    @ResponseStatus(HttpStatus.OK)
    @GetMapping
    fun findAll(): List<User> = userService.findAll()

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/{id}")
    fun userById(id: Long) = userService.userById(id)
}