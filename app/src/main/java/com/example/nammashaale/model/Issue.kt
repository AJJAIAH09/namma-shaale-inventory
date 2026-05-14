package com.example.nammashaale.model

data class Issue(
    val id: String = "",
    val assetId: String = "",
    val description: String = "",
    val date: Long = System.currentTimeMillis()
)