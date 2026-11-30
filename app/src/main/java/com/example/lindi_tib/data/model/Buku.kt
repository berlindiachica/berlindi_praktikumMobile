package com.example.lindi_tib.data.model

import com.google.gson.annotations.SerializedName

class Buku (
    val id: Long,
    val judul: String,
    val penulis: String,
    @SerializedName("created_at")
    val createdAt: String? = null
)