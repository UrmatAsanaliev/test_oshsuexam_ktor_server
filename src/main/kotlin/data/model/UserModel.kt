package com.sbastudio.data.model

import io.ktor.server.auth.Principal

data class UserModel(
    val id: Int,
    val email: String,
    val login: String,
    val password: String,
    val firstName: String,
    val lastName: String,
    val isActive: Boolean,
    val role: RoleModel
): Principal