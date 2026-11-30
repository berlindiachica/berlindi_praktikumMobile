package com.example.lindi_tib.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    const val BASE_URL = "https://ohdpfsdnadtrilkmlmsc.supabase.co/rest/v1/"
    const val API_KEY = "sb_publishable_dGDYPNLfP-xDBjJKFU065w_f0rDfEed"
    val service: BukuApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(BukuApiService::class.java)
    }
}