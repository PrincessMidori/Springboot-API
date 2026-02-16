package com.example.ahoikapptn.model

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document("burgers")
data class Burger(
    @Id val id: String? = null,
    val name: String,
    val price: Double,
    val weight: Int,
    val isVegetarian: Boolean,
    val description: String,
    val imageUrl: String,
    val ingredients: List<String> = emptyList(),
    val allergens: List<String> = emptyList(),
    val available: Boolean = true
)