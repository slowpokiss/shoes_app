package com.shoes_app.back.products

data class ProductsDTO (
    val id: Int,
    val categoryId: Int,
    val title: String,
    val sku: String,
    val manufacturer: String,
    val color: String,
    val material: String,
    val reason: String,
    val season: String,
    val heelSize: String,
    val price: Long,
    val oldPrice: Long?,
    val images: List<String>?
)
