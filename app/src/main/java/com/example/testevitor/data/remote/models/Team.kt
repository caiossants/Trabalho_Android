package com.example.testevitor.data.remote.models

import com.google.gson.annotations.SerializedName

data class Team(
    @SerializedName("time_id")
    val id: Int,
    @SerializedName("nome_popular")
    val name: String?,
    @SerializedName("escudo")
    val logo: String?
)
