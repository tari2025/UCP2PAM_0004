
package com.example.ternak.viewmodel

import android.app.Application
import androidx.compose.runtime.*
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternak.datastore.TokenDataStore
import com.example.ternak.model.Hewan
import com.example.ternak.model.HewanRequest
import com.example.ternak.repository.HewanRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch

class HewanViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository = HewanRepository(
        TokenDataStore(application)
    )

    var daftarHewan by mutableStateOf<List<Hewan>>(emptyList())
        private set

    var detailHewan by mutableStateOf<Hewan?>(null)
        private set

    var loading by mutableStateOf(false)
        private set

    var error by mutableStateOf("")
        private set

    private fun execute(
        onSuccess: () -> Unit = {},
        action: suspend () -> Unit
    ) {
        if (loading) return

        loading = true
        error = ""

        viewModelScope.launch {
            try {
                action()
                loading = false
                onSuccess()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                error = e.message ?: "Terjadi kesalahan"
            } finally {
                loading = false
            }
        }
    }

    fun getHewan() {
        execute {
            daftarHewan = repository.getHewan()
        }
    }

    fun getDetail(id: Int) {
        execute {
            detailHewan = null
            detailHewan = repository.getDetail(id)
        }
    }

    fun tambahHewan(
        request: HewanRequest,
        onSuccess: () -> Unit
    ) {
        execute(onSuccess) {
            repository.tambahHewan(request)
            daftarHewan = repository.getHewan()
        }
    }

    fun editHewan(
        id: Int,
        request: HewanRequest,
        onSuccess: () -> Unit
    ) {
        execute(onSuccess) {
            repository.editHewan(id, request)
            detailHewan = repository.getDetail(id)
            daftarHewan = repository.getHewan()
        }
    }

    fun hapusHewan(
        id: Int,
        onSuccess: () -> Unit
    ) {
        execute(onSuccess) {
            repository.hapusHewan(id)
            detailHewan = null
            daftarHewan = repository.getHewan()
        }
    }

    fun beliHewan(
        hewan: Hewan,
        onSuccess: () -> Unit
    ) {
        execute(onSuccess) {
            val terbaru = repository.getDetail(hewan.id)

            if (terbaru.status != "tersedia") {
                error("Hewan sudah terjual")
            }

            val request = HewanRequest(
                nama = terbaru.nama,
                jenis = terbaru.jenis,
                tanggal_lahir = terbaru.tanggal_lahir,
                harga = terbaru.harga,
                status = "terjual"
            )

            repository.editHewan(terbaru.id, request)
            detailHewan = repository.getDetail(terbaru.id)
            daftarHewan = repository.getHewan()
        }
    }

    fun clearError() {
        error = ""
    }

    fun clearData() {
        daftarHewan = emptyList()
        detailHewan = null
        error = ""
    }
}
