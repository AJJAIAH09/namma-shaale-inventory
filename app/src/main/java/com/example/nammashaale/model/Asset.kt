package com.example.nammashaale.model

data class Asset(

    val id: String = "",

    val name: String = "",

    val serialNumber: String = "",

    val category: String = "",

    val condition: String = "",

    val imageUrl: String = ""
)

enum class AssetCategory {
    LAB,
    SPORTS,
    ELECTRONICS
}