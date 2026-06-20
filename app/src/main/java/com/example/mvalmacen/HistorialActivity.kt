package com.example.mvalmacen

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mvalmacen.databinding.ActivityHistorialBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HistorialActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistorialBinding
    private lateinit var adapter: HistorialAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistorialBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvHistorial.layoutManager = LinearLayoutManager(this)
        adapter = HistorialAdapter(emptyList())
        binding.rvHistorial.adapter = adapter

        cargarDatos()
    }

    private fun cargarDatos() {
        lifecycleScope.launch {
            val lista = withContext(Dispatchers.IO) {
                AppDatabase.getDatabase(this@HistorialActivity).almacenDao().obtenerEntradas()
            }
            
            if (lista.isEmpty()) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.rvHistorial.visibility = View.GONE
            } else {
                binding.tvEmpty.visibility = View.GONE
                binding.rvHistorial.visibility = View.VISIBLE
                adapter.updateData(lista)
            }
        }
    }
}
