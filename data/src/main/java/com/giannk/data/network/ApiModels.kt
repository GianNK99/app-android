package com.giannk.data.network

data class LoginRequest(val username: String, val password: String)
data class LoginResponse(val id: Int, val name: String, val email: String)
data class UserDto(val id: Int, val name: String, val email: String)
