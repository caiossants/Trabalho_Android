package com.example.testevitor.data.remote

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("Authorization", "Bearer live_373e20c63f05370219b84e6d8d5d84") // substitua pelo seu token real
                .build()
            chain.proceed(request)
        }
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.api-futebol.com.br/v1/") // URL corrigida
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: FootballApi by lazy {
        retrofit.create(FootballApi::class.java)
    }
}
