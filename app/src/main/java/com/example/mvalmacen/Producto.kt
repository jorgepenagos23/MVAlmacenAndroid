package com.example.mvalmacen

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "productos")
data class Producto(
    @PrimaryKey val sku: String,
    val nombre: String,
    val descripcion: String? = null
)
