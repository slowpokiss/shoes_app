package com.shoes_app.back.products

import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.stereotype.Repository

@Repository
class ProductsRepository(private val jdbc: NamedParameterJdbcTemplate) {
    fun findProducts(categoryId: Int, offset: Int, q: String?): List<ProductsDTO> {
        val baseSql = StringBuilder(
            """
            SELECT  id, category_id, title, sku, manufacturer, color, material, reason, season, heel_size, price, old_price, images 
            FROM public.products
            WHERE category_id = :categoryId
            """.trimIndent()
        )

        val params = MapSqlParameterSource()
        .addValue("categoryId", categoryId)
        .addValue("limit", 6)
        .addValue("offset", offset)

        val search = q?.trim()?.lowercase()
        if (!search.isNullOrBlank()) {
            baseSql.append(
                """
                AND (
                    LOWER(title) LIKE :searchLike
                    OR LOWER(color) = :searchEq
                )
    """.trimIndent()
            )
            params.addValue("searchLike", "%$search%")
            params.addValue("searchEq", search)
        }

        baseSql.append("\nLIMIT :limit OFFSET :offset")

        return jdbc.query(baseSql.toString(), params) { rs, _ ->
            ProductsDTO(
                id = rs.getInt("id"),
                categoryId = rs.getInt("category_id"),
                title = rs.getString("title"),
                sku = rs.getString("sku"),
                manufacturer = rs.getString("manufacturer"),
                color = rs.getString("color"),
                material = rs.getString("material"),
                reason = rs.getString("reason"),
                season = rs.getString("season"),
                heelSize = rs.getString("heel_size"),
                price = rs.getLong("price"),
                oldPrice = rs.getLong("old_price").takeIf { !rs.wasNull() },
                images = (rs.getArray("images").array as Array<*>).map { it as String }
            )
        }
    }
}
