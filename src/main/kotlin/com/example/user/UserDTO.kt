package com.example.crm.domain.user.model

import com.example.permission.Permission
import com.example.role.Role


data class UserDTO(
    var id: String,
    var userName: String,
    var password: String,
    var email: String,
    var role: Set<Role> = setOf(),
    var onlineStatus: Boolean


){
    constructor(email: String, password: String, permissions: Set<Permission>) : this(email, password, setOf(), permissions)
}