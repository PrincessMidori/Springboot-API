package com.example.ahoikapptn.repository

import com.example.ahoikapptn.model.Drink
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface DrinkRepository : MongoRepository<Drink, String> {
    fun findByNameContainingIgnoreCase(name: String): List<Drink>
    fun findByPriceBetween(min: Double, max: Double): List<Drink>
}