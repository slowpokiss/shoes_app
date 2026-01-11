package com.shoes_app.back.extendProduct

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/products")
class ExtendProductController(
    private val repo: ExtendProductRepository
) {

    @GetMapping("/{id}")
    fun getById(@PathVariable id: Int): ExtendProductDTO =
        repo.findById(id) ?: throw ResponseStatusException(HttpStatus.NOT_FOUND)
}
