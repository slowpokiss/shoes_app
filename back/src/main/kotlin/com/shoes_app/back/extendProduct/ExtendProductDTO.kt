package com.shoes_app.back.extendProduct

data class ExtendProductSizeDTO(
    val size: String,
    val available: Boolean
)

data class ExtendProductDTO(
    val id: Int,
    val categoryId: Int,
    val title: String,
    val sku: String,
    val manufacturer: String?,
    val color: String?,
    val material: String?,
    val reason: String?,
    val season: String?,
    val heelSize: String?,
    val price: String,
    val oldPrice: String?,
    val images: List<String>?,
    val sizes: List<ExtendProductSizeDTO>
)
