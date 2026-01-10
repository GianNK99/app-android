package com.giannk.domain.entity

data class DinnerTable (
    val id: String,
    val name: String,
    val seats: Int = 0,
    val status: TableStatus = TableStatus.FREE
)
enum class TableStatus { FREE, OCCUPIED, RESERVED }
