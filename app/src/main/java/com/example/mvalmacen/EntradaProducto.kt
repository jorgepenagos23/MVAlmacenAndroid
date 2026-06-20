package com.example.mvalmacen

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "entradas_inventario")
data class EntradaProducto(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sku: String,
    val cantidadPorTarima: Int,
    val numeroTarimas: Int,
    val fecha: Long = System.currentTimeMillis(),
    val proveedor: String? = null,
    val selloTransporte: String? = null
)
