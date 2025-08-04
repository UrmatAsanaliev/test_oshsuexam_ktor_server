package com.sbastudio.domain.usecase

import com.sbastudio.authentication.JwtService
import com.sbastudio.data.model.UserModel
import com.sbastudio.domain.repository.UserRepository

class UserUseCase(
    private val userRepository: UserRepository,
    private val jwtService: JwtService
) {

    suspend fun createUser(userModel: UserModel) = userRepository.insertUser(userModel)

    suspend fun findUserByEmail(email: String) = userRepository.getUserByEmail(email)

    fun generateToken(user: UserModel) = jwtService.generateToken(user)
}