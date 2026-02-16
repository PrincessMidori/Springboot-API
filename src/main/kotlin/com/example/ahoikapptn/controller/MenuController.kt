package com.example.ahoikapptn.controller

import com.example.ahoikapptn.model.Burger
import com.example.ahoikapptn.model.Drink
import com.example.ahoikapptn.repository.BurgerRepository
import com.example.ahoikapptn.repository.DrinkRepository
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import java.util.*

@RestController
@RequestMapping("/api/menu")
class MenuController(
    private val burgerRepo: BurgerRepository,
    private val drinkRepo: DrinkRepository
) {

    // burgers

    @GetMapping("/burgers")
    fun getBurgers(
        @RequestParam(required = false) name: String?,
        @RequestParam(required = false) minPrice: Double?,
        @RequestParam(required = false) maxPrice: Double?
    ): List<Burger> {
        return when {
            name != null -> burgerRepo.findByNameContainingIgnoreCase(name)
            minPrice != null && maxPrice != null -> burgerRepo.findByPriceBetween(minPrice, maxPrice)
            else -> burgerRepo.findAll()
        }
    }

    @GetMapping("/burgers/{id}")
    fun getBurger(@PathVariable id: String): Optional<Burger> = burgerRepo.findById(id)

    @PostMapping("/burgers")
    @ResponseStatus(HttpStatus.CREATED)
    fun addBurger(@RequestBody burger: Burger): Burger = burgerRepo.save(burger)

    // drinks

    @GetMapping("/drinks")
    fun getDrinks(
        @RequestParam(required = false) name: String?,
        @RequestParam(required = false) minPrice: Double?,
        @RequestParam(required = false) maxPrice: Double?
    ): List<Drink> {
        return when {
            name != null -> drinkRepo.findByNameContainingIgnoreCase(name)
            minPrice != null && maxPrice != null -> drinkRepo.findByPriceBetween(minPrice, maxPrice)
            else -> drinkRepo.findAll()
        }
    }

    @GetMapping("/drinks/{id}")
    fun getDrink(@PathVariable id: String): Optional<Drink> = drinkRepo.findById(id)

    @PostMapping("/drinks")
    @ResponseStatus(HttpStatus.CREATED)
    fun addDrink(@RequestBody drink: Drink): Drink = drinkRepo.save(drink)
}