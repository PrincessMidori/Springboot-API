package com.example.ahoikapptn.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("drinks")
data class Drink(
    @Id val id: String? = null,
    val name: String,
    val price: Double,
    val imageUrl: String,
    val description: String,
    val size: Int,
    val available: Boolean = true
)