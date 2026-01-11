package com.shoes_app.back.extendProduct

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.stereotype.Repository

@Repository
class ExtendProductRepository(private val jdbc: NamedParameterJdbcTemplate) {
    fun findById(id: Int): ExtendProductDTO? {
        val params = MapSqlParameterSource("id", id)

        val base = jdbc.query(
            """
            SELECT id, category_id, title, sku, manufacturer, color, material, reason, season,
                   heel_size, price, old_price, images
            FROM public.products
            WHERE id = :id
            """.trimIndent(),
            params
        ) { rs, _ ->
            val oldPrice = (rs.getObject("old_price") as? Number)?.toLong()?.toString()
            val images = (rs.getArray("images")?.array as? Array<*>)?.mapNotNull { it as? String }

            ExtendProductDTO(
                id = rs.getInt("id"),
                categoryId = rs.getInt("category_id"),
                title = requireNotNull(rs.getString("title")),
                sku = requireNotNull(rs.getString("sku")),
                manufacturer = rs.getString("manufacturer"),
                color = rs.getString("color"),
                material = rs.getString("material"),
                reason = rs.getString("reason"),
                season = rs.getString("season"),
                heelSize = rs.getString("heel_size"),
                price = rs.getLong("price").toString(),
                oldPrice = oldPrice,
                images = images,
                sizes = emptyList()
            )
        }.firstOrNull() ?: return null

        val sizes = jdbc.query(
            """
            SELECT size, available
            FROM public.product_sizes
            WHERE product_id = :id
            ORDER BY size
            """.trimIndent(),
            params
        ) { rs, _ ->
            ExtendProductSizeDTO(
                size = rs.getString("size"),
                available = rs.getBoolean("available")
            )
        }

        return base.copy(sizes = sizes)
    }
}
