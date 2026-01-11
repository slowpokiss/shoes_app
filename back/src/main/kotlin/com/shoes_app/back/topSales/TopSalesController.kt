package com.shoes_app.back.topSales

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api")
class TopSalesController(private val repo: TopSalesRepository) {
    @GetMapping("/top-sales")
    fun topSales() = repo.findTopSales()
}
