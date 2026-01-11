package com.shoes_app.back.categories

import org.springframework.jdbc.core.JdbcTemplate
import org.springframework.stereotype.Repository

@Repository
class CategoryRepository(private val jdbcTemplate: JdbcTemplate) {
    fun findAll(): List<CategoryDto> {
        val sql = """
            SELECT id, title
            FROM public.categories
            ORDER BY id
        """.trimIndent()

        return jdbcTemplate.query(sql) { rs, _ ->
            CategoryDto(
                id = rs.getInt("id"),
                title = rs.getString("title")
            )
        }
    }
}
