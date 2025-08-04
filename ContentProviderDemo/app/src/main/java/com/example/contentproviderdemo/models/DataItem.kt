package com.example.contentproviderdemo.models

data class DataItem(
    val id: Long,
    val title: String,
    val description: String,
    val type: DataType
)

enum class DataType {
    CONTACT,
    IMAGE,
    NOTE
}