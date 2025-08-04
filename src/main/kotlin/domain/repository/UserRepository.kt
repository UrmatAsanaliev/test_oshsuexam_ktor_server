package com.sbastudio.domain.repository

import com.sbastudio.data.model.UserModel

interface UserRepository {

    suspend fun getUserByEmail(email: String): UserModel?

    suspend fun insertUser(user: UserModel)
}