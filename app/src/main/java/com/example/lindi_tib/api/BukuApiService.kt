package com.example.lindi_tib.api
import com.example.lindi_tib.data.model.Buku
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Query

interface BukuApiService {
    @Headers("Accept-Profile: mobile")
    @GET("buku")
    suspend fun getBuku(
        @Header("apikey") apiKey: String,
        @Query("select") columns: String = "*",
        @Query("order") order: String = "id.desc"
    ): List<Buku>
    @Headers("Content-Profile: mobile")
    @POST("buku")
    suspend fun addBuku(
        @Header("apikey") apiKey: String,
        @Body body: Map<String, String>
    ): Response<Unit>
    @Headers("Content-Profile: mobile")
    @PATCH("buku")
    suspend fun editBuku(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String,
        @Body body: Map<String, String>
    ): Response<Unit>
    @Headers("Content-Profile: mobile")
    @DELETE("buku")
    suspend fun deleteBuku(
        @Header("apikey") apiKey: String,
        @Query("id") idFilter: String
    ): Response<Unit>
}