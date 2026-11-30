package com.example.lindi_tib.buku

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.core.view.isVisible
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lindi_tib.api.RetrofitClient
import com.example.lindi_tib.data.model.Buku
import com.example.lindi_tib.databinding.FragmentBukuBinding
import kotlinx.coroutines.launch


class BukuFragment : Fragment() {

    private var _binding: FragmentBukuBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: BukuAdapter
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBukuBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.toolbar.title = "Katalog Buku"
        adapter = BukuAdapter(
            onEdit = { buku -> openForm(buku) },
            onDelete = { buku -> confirmDelete(buku) }
        )
        binding.rvBuku.layoutManager = LinearLayoutManager(requireContext())
        binding.rvBuku.adapter = adapter
        binding.fabAddBuku.setOnClickListener { openForm() }
    }
    override fun onResume() {
        super.onResume()
        if (_binding != null) loadBuku()
    }
    private fun openForm(buku: Buku? = null) {
        val intent = Intent(requireContext(), BukuFormActivity::class.java)
        if (buku != null) {
            intent.putExtra("id", buku.id)
            intent.putExtra("judul", buku.judul)
            intent.putExtra("penulis", buku.penulis)
        }
        startActivity(intent)
    }
    private fun loadBuku() {
        viewLifecycleOwner.lifecycleScope.launch {

            try {
                val buku = RetrofitClient.service.getBuku(

                    RetrofitClient.API_KEY
                )

                if (_binding == null) return@launch
                adapter.updateBuku(buku)
            } catch (e: Exception) {
                if (_binding != null) {
                    Toast.makeText(
                        requireContext(),
                        "Gagal memuat daftar buku",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
    private fun confirmDelete(buku: Buku) {
        AlertDialog.Builder(requireContext())
            .setTitle("Hapus buku")
            .setMessage("Hapus buku '${buku.judul}'?")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {

                    try {
                        val response = RetrofitClient.service.deleteBuku(
                            RetrofitClient.API_KEY, "eq.${buku.id}"
                        )

                        if (response.isSuccessful) loadBuku()
                        else Toast.makeText(
                            requireContext(),
                            "Gagal: ${response.code()}",
                            Toast.LENGTH_SHORT
                        ).show()
                    } catch (e: Exception) {
                        Toast.makeText(
                            requireContext(),

                            "Koneksi gagal", Toast.LENGTH_SHORT

                        ).show()
                    }
                }
            }.show()
    }
    override fun onDestroyView() {
        binding.rvBuku.adapter = null
        _binding = null
        super.onDestroyView()
    }
}