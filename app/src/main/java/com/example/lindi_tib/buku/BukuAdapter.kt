package com.example.lindi_tib.buku

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.lindi_tib.data.model.Buku
import com.example.lindi_tib.databinding.ItemBukuBinding

class BukuAdapter (
    private val onEdit: (Buku) -> Unit,
    private val onDelete: (Buku) -> Unit
) : RecyclerView.Adapter<BukuAdapter.BukuViewHolder>() {
    private val items = mutableListOf<Buku>()
    class BukuViewHolder(val binding: ItemBukuBinding) :
        RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(
        parent: ViewGroup, viewType: Int
    ): BukuViewHolder {
        val binding = ItemBukuBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return BukuViewHolder(binding)
    }
    override fun onBindViewHolder(holder: BukuViewHolder, position: Int) {
        val buku = items[position]
        holder.binding.tvJudul.text = buku.judul
        holder.binding.tvPenulis.text = buku.penulis
        holder.binding.btnEdit.setOnClickListener { onEdit(buku) }
        holder.binding.btnDelete.setOnClickListener { onDelete(buku) }
    }
    override fun getItemCount(): Int = items.size
    fun updateBuku(newBuku: List<Buku>) {
        items.clear()
        items.addAll(newBuku)
        notifyDataSetChanged()
    }
}
