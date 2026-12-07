package com.example.ternak.network



import com.example.ternak.model.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @POST("auth/register")
    suspend fun register(
        @Body request: RegisterRequest
    ): RegisterResponse

    @POST("auth/login")
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResponse

    @GET("hewan")
    suspend fun getHewan(
        @Header("Authorization") token: String
    ): ApiResponse<List<Hewan>>

    @GET("hewan/{id}")
    suspend fun getDetailHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): ApiResponse<Hewan>

    @POST("hewan")
    suspend fun tambahHewan(
        @Header("Authorization") token: String,
        @Body request: HewanRequest
    ): ApiResponse<Hewan>

    @PUT("hewan/{id}")
    suspend fun editHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int,
        @Body request: HewanRequest
    ): ApiResponse<Hewan>

    @DELETE("hewan/{id}")
    suspend fun hapusHewan(
        @Header("Authorization") token: String,
        @Path("id") id: Int
    ): Response<Unit>
}