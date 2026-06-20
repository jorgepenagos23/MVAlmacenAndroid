package com.example.mvalmacen

import android.content.Context
import androidx.room.*

@Dao
interface AlmacenDao {
    // Productos (SKUs)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarProducto(producto: Producto)

    @Query("SELECT * FROM productos")
    suspend fun obtenerProductos(): List<Producto>

    @Query("SELECT sku FROM productos")
    suspend fun obtenerSkus(): List<String>

    // Entradas
    @Insert
    suspend fun insertarEntrada(entrada: EntradaProducto)

    @Query("SELECT * FROM entradas_inventario ORDER BY fecha DESC")
    suspend fun obtenerEntradas(): List<EntradaProducto>
}

@Database(entities = [EntradaProducto::class, Producto::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun almacenDao(): AlmacenDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "almacen_db"
                )
                .fallbackToDestructiveMigration() // Para simplificar cambios de esquema en desarrollo
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
