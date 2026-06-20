package com.example.mvalmacen

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mvalmacen.databinding.ItemEntradaBinding
import java.text.SimpleDateFormat
import java.util.*

class HistorialAdapter(private var entradas: List<EntradaProducto>) :
    RecyclerView.Adapter<HistorialAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemEntradaBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEntradaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val entrada = entradas[position]
        val context = holder.itemView.context
        
        holder.binding.tvSkuValue.text = entrada.sku
        
        val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
        holder.binding.tvFecha.text = sdf.format(Date(entrada.fecha))
        
        holder.binding.tvDetalle.text = "${entrada.numeroTarimas} tarimas de ${entrada.cantidadPorTarima} uds. c/u"
        
        val total = entrada.numeroTarimas * entrada.cantidadPorTarima
        holder.binding.tvTotal.text = "Total: $total unidades"
    }

    override fun getItemCount() = entradas.size

    fun updateData(newEntradas: List<EntradaProducto>) {
        entradas = newEntradas
        notifyDataSetChanged()
    }
}
