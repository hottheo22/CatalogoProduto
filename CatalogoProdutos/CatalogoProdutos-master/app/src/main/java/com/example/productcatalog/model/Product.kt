package com.example.productcatalog.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val imageUrl: String,
    val description: String,
    val category: Category
)

enum class Category {
    ELECTRONICS, CLOTHING, BOOKS, ALL
}
