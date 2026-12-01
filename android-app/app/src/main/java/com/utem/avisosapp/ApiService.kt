package com.utem.avisosapp

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

/** Endpoints de la API de Django */
interface ApiService {
    @GET("api/avisos/")
    suspend fun obtenerAvisos(): List<Aviso>
}

/** Cliente Retrofit (librería para consumir APIs) */
object RetrofitClient {
    // 10.0.2.2 = "localhost" de tu PC visto desde el emulador.
    // En un celular físico cambia por la IP de tu PC, ej. "http://192.168.1.50:8000/"
    private const val BASE_URL = "http://10.0.2.2:8000/"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
