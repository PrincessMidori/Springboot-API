package com.example.ahoikapptn.repository

import com.example.ahoikapptn.model.Burger
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Repository

@Repository
interface BurgerRepository : MongoRepository<Burger, String> {
    fun findByNameContainingIgnoreCase(name: String): List<Burger>
    fun findByPriceBetween(min: Double, max: Double): List<Burger>
}