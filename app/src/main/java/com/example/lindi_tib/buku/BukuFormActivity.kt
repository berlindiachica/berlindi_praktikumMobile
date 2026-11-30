
package com.example.lindi_tib.buku

import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.lindi_tib.R
import com.example.lindi_tib.api.RetrofitClient
import com.example.lindi_tib.databinding.ActivityBukuFormBinding
import kotlinx.coroutines.launch

class BukuFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityBukuFormBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityBukuFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        val isEdit = intent.hasExtra("id")
        val bukuId = intent.getLongExtra("id", 0)

        setSupportActionBar(binding.toolbar)

        supportActionBar?.apply {
            title = if (isEdit) "Edit Buku" else "Tambah Buku"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
        }

        binding.btnSaveBuku.text = if (isEdit) "Update" else "Simpan"

        if (isEdit) {
            binding.etJudul.setText(intent.getStringExtra("judul"))
            binding.etPenulis.setText(intent.getStringExtra("penulis"))
        }

        binding.btnSaveBuku.setOnClickListener {

            val judul = binding.etJudul.text.toString().trim()
            val penulis = binding.etPenulis.text.toString().trim()

            if (judul.isBlank() || penulis.isBlank()) {
                Toast.makeText(
                    this,
                    "Isi judul dan penulis",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val data = mapOf(
                "judul" to judul,
                "penulis" to penulis
            )

            binding.btnSaveBuku.isEnabled = false

            lifecycleScope.launch {
                try {
                    val api = RetrofitClient.service

                    val response = if (isEdit) {
                        api.editBuku(
                            RetrofitClient.API_KEY,
                            "eq.$bukuId",
                            data
                        )
                    } else {
                        api.addBuku(
                            RetrofitClient.API_KEY,
                            data
                        )
                    }

                    if (response.isSuccessful) {

                        Toast.makeText(
                            this@BukuFormActivity,
                            if (isEdit) "Buku berhasil diupdate"
                            else "Buku berhasil ditambahkan",
                            Toast.LENGTH_SHORT
                        ).show()

                        setResult(RESULT_OK)
                        finish()

                    } else {

                        val error = response.errorBody()?.string()

                        Toast.makeText(
                            this@BukuFormActivity,
                            "Gagal: ${response.code()} - $error",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                } catch (e: Exception) {

                    Toast.makeText(
                        this@BukuFormActivity,
                        "Koneksi gagal: ${e.message}",
                        Toast.LENGTH_LONG
                    ).show()

                } finally {
                    binding.btnSaveBuku.isEnabled = true
                }
            }
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}
