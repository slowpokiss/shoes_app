package com.shoes_app.back.topSales

import com.shoes_app.back.products.ProductsDTO
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate
import org.springframework.stereotype.Repository

@Repository
class TopSalesRepository(private val jdbc: NamedParameterJdbcTemplate) {
    private val topSaleIds = listOf(66, 65, 73)
    fun findTopSales(): List<ProductsDTO> =
        jdbc.query(
            """
            SELECT  id, category_id, title, sku, manufacturer, color, material, reason, season, heel_size, price, old_price, images
            FROM public.products
            WHERE id IN (:ids)
            """.trimIndent(),
            MapSqlParameterSource("ids", topSaleIds)
        ) { rs, _ ->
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
