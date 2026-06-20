package com.example.mvalmacen

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mvalmacen.databinding.ActivityAltaSkuBinding
import kotlinx.coroutines.launch

class AltaSkuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAltaSkuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAltaSkuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnGuardarSku.setOnClickListener {
            val sku = binding.etSku.text.toString()
            val nombre = binding.etNombre.text.toString()

            if (sku.isBlank() || nombre.isBlank()) {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val producto = Producto(sku = sku, nombre = nombre)

            lifecycleScope.launch {
                AppDatabase.getDatabase(this@AltaSkuActivity).almacenDao().insertarProducto(producto)
                runOnUiThread {
                    Toast.makeText(this@AltaSkuActivity, "Producto $sku registrado", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }
}
