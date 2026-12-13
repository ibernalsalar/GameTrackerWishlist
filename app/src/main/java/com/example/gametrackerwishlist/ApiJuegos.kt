package com.example.gametrackerwishlist

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiJuegos {
    @GET("deals")
    suspend fun obtenerOfertas(
        @Query("pageNumber") pagina: Int = 0,
        @Query("pageSize") tamano: Int = 20,
        @Query("title") busqueda: String? = null
    ): List<JuegoOferta>

    @GET("games")
    suspend fun obtenerDetalle(
        @Query("id") idJuego: String
    ): JuegoDetalle
}

object RetrofitClient {
    private const val BASE_URL = "https://www.cheapshark.com/api/1.0/"
    private const val USER_AGENT = "GameTrackerWishlist/1.0 (gametrackerwishlist@example.com)"

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor { chain ->
                val request = chain.request().newBuilder()
                    .header("User-Agent", USER_AGENT)
                    .build()
                chain.proceed(request)
            }
            .build()
    }

    val api: ApiJuegos by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiJuegos::class.java)
    }
}