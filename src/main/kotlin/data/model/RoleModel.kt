package com.sbastudio.data.model

import com.sbastudio.utils.Constants

enum class RoleModel {
    ADMIN, TEACHER, STUDENT
}

fun String.getRoleByString(): RoleModel {
    return when(this) {
        Constants.Role.ADMIN -> RoleModel.ADMIN
        Constants.Role.TEACHER -> RoleModel.TEACHER
        else -> RoleModel.STUDENT
    }
}


fun RoleModel.getStringByRole(): String {
    return when(this) {
        RoleModel.ADMIN -> Constants.Role.ADMIN
        RoleModel.TEACHER -> Constants.Role.TEACHER
        else -> Constants.Role.STUDENT
    }
}