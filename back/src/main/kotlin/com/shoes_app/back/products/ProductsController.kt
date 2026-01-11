package com.shoes_app.back.products

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController
import kotlin.math.max

@RestController
@RequestMapping("/api")
class ProductsController(private val repo: ProductsRepository) {
    @GetMapping("/products")
    fun getProducts(
        @RequestParam(required = false) categoryId: Int?,
        @RequestParam(required = false) offset: Int?,
        @RequestParam(required = false, name = "q") q: String?
    ): List<ProductsDTO> {
        val safeCategoryId = categoryId ?: 13
        val safeOffset = max(offset ?: 0, 0)
        return repo.findProducts(safeCategoryId, safeOffset, q)
    }
}
