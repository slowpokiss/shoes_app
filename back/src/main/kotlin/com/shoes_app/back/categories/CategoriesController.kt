package com.shoes_app.back.categories

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class CategoryController(private val repo: CategoryRepository) {
    @GetMapping("/categories")
    fun categories(): List<CategoryDto> = repo.findAll()
}
