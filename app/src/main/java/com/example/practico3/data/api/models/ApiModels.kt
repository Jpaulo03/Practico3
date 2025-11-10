package com.example.practico3.data.api.models

import com.google.gson.annotations.SerializedName

data class ApiViaje(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String,
    @SerializedName("username") val username: String,
    @SerializedName("country") val country: String,
    @SerializedName("description") val description: String? = null
)

data class ApiLugar(
    @SerializedName("id") val id: Int? = null,
    @SerializedName("name") val name: String,
    @SerializedName("city") val city: String,
    @SerializedName("trip_id") val tripId: Int,
    @SerializedName("description") val description: String? = null,
    @SerializedName("image_url") val imageUrl: String? = null,
    @SerializedName("time_to_spend") val timeToSpend: String? = null,
    @SerializedName("price") val price: String? = null,
    @SerializedName("directions") val directions: String? = null
)

data class ApiResponse<T>(
    @SerializedName("success") val success: Boolean,
    @SerializedName("data") val data: T? = null,
    @SerializedName("message") val message: String? = null
)
