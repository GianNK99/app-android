package com.giannk.featurelogin.ui

import com.giannk.domain.entity.User

data class LoginState(
    val username: String = "",
    val password: String = "",
    val loading: Boolean = false,
    val user: User? = null,
    val error: String? = null
)
