package com.example.ternak.repository

import com.example.ternak.datastore.TokenDataStore
import com.example.ternak.model.Hewan
import com.example.ternak.model.HewanRequest
import com.example.ternak.network.RetrofitClient

class HewanRepository(
    private val tokenDataStore: TokenDataStore
) {

    private val api = RetrofitClient.apiService

    private suspend fun token(): String {
        val token = tokenDataStore.getToken()
            ?: error("Silakan login terlebih dahulu")

        return "Bearer $token"
    }

    suspend fun getHewan(): List<Hewan> {
        return api.getHewan(token()).data
            ?: error("Data hewan tidak ditemukan")
    }

    suspend fun getDetail(id: Int): Hewan {
        return api.getDetailHewan(token(), id).data
            ?: error("Hewan tidak ditemukan")
    }

    suspend fun tambahHewan(
        request: HewanRequest
    ) {
        api.tambahHewan(token(), request)
    }

    suspend fun editHewan(
        id: Int,
        request: HewanRequest
    ) {
        api.editHewan(token(), id, request)
    }

    suspend fun hapusHewan(id: Int) {
        val response = api.hapusHewan(token(), id)

        if (!response.isSuccessful) {
            error("Gagal menghapus hewan")
        }
    }
}