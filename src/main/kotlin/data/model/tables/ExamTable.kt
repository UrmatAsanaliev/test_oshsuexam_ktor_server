package com.sbastudio.data.model.tables

import com.sbastudio.UserService.Users.autoIncrement
import com.sbastudio.UserService.Users.integer
import com.sbastudio.UserService.Users.references
import com.sbastudio.UserService.Users.varchar
import org.jetbrains.exposed.sql.Column
import org.jetbrains.exposed.sql.Table

object ExamTable: Table() {
    val id: Column<Int> = integer("exam_id").autoIncrement()
    val exam_owner: Column<Int> = integer("exam_owner").references(UserTable.id)
    val timer: Column<String> = varchar("exam_timer", 64)

    override val primaryKey: PrimaryKey = PrimaryKey(id)
}