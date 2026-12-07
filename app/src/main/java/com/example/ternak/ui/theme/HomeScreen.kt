
package com.example.ternak.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ternak.model.Hewan
import java.text.NumberFormat
import java.util.Locale

fun formatRupiah(harga: Int): String {
    return "Rp" + NumberFormat
        .getNumberInstance(Locale("id", "ID"))
        .format(harga)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    daftarHewan: List<Hewan>,
    loading: Boolean = false,
    error: String = "",
    onDetailClick: (Int) -> Unit,
    onTambahClick: () -> Unit,
    onRefreshClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    val hijau = Color(0xFF287A35)
    val hijauGelap = Color(0xFF145522)

    var pencarian by remember {
        mutableStateOf("")
    }

    var filter by remember {
        mutableStateOf("Semua")
    }

    var dialogLogout by remember {
        mutableStateOf(false)
    }

    val hasilPencarian = daftarHewan.filter { hewan ->
        val cocokNama = hewan.nama.contains(
            pencarian, ignoreCase = true
        )

        val cocokJenis = hewan.jenis.contains(
            pencarian, ignoreCase = true
        )

        val cocokStatus = filter == "Semua" ||
                hewan.status.equals(
                    filter, ignoreCase = true
                )

        (cocokNama || cocokJenis) && cocokStatus
    }

    Scaffold(
        containerColor = Color(0xFFF6F8F5),

        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "TernakKU",
                            color = hijauGelap,
                            fontWeight = FontWeight.Bold,
                            fontSize = 24.sp
                        )

                        Text(
                            text = "Manajemen Peternakan",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                },

                actions = {
                    IconButton(onClick = onRefreshClick) {
                        Icon(
                            Icons.Default.Refresh,
                            contentDescription = "Refresh",
                            tint = hijau
                        )
                    }

                    IconButton(
                        onClick = { dialogLogout = true }
                    ) {
                        Icon(
                            Icons.Default.ExitToApp,
                            contentDescription = "Logout",
                            tint = hijau
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        },

        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onTambahClick,
                containerColor = hijau,
                contentColor = Color.White,
                icon = {
                    Icon(
                        Icons.Default.Add,
                        contentDescription = null
                    )
                },
                text = {
                    Text("Tambah Hewan")
                }
            )
        }
    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),

            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 16.dp,
                bottom = 100.dp
            ),

            verticalArrangement =
                Arrangement.spacedBy(12.dp)
        ) {

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = hijauGelap
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {
                        Text(
                            "Ringkasan Peternakan",
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )

                        Spacer(Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement =
                                Arrangement.SpaceEvenly
                        ) {
                            RingkasanItem(
                                "Total",
                                daftarHewan.size
                            )

                            RingkasanItem(
                                "Tersedia",
                                daftarHewan.count {
                                    it.status.equals(
                                        "tersedia", true
                                    )
                                }
                            )

                            RingkasanItem(
                                "Terjual",
                                daftarHewan.count {
                                    it.status.equals(
                                        "terjual", true
                                    )
                                }
                            )
                        }
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = pencarian,
                    onValueChange = { pencarian = it },

                    modifier = Modifier.fillMaxWidth(),

                    placeholder = {
                        Text("Cari nama atau jenis hewan")
                    },

                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = "Cari"
                        )
                    },

                    trailingIcon = {
                        if (pencarian.isNotEmpty()) {
                            IconButton(
                                onClick = { pencarian = "" }
                            ) {
                                Icon(
                                    Icons.Default.Close,
                                    contentDescription = "Hapus pencarian"
                                )
                            }
                        }
                    },

                    singleLine = true,
                    shape = RoundedCornerShape(14.dp)
                )
            }

            item {
                Row(
                    horizontalArrangement =
                        Arrangement.spacedBy(8.dp)
                ) {
                    listOf(
                        "Semua",
                        "Tersedia",
                        "Terjual"
                    ).forEach { status ->

                        FilterChip(
                            selected = filter == status,
                            onClick = { filter = status },
                            label = { Text(status) },

                            colors = FilterChipDefaults
                                .filterChipColors(
                                    selectedContainerColor = hijau,
                                    selectedLabelColor = Color.White
                                )
                        )
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment =
                        Alignment.CenterVertically
                ) {
                    Text(
                        "Daftar Hewan",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.weight(1f))

                    Text(
                        "${hasilPencarian.size} data",
                        color = hijau,
                        fontSize = 13.sp
                    )
                }
            }

            if (loading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = hijau
                        )
                    }
                }
            }

            if (error.isNotBlank()) {
                item {
                    Text(
                        text = error,
                        color = MaterialTheme.colorScheme.error
                    )

                    TextButton(
                        onClick = onRefreshClick
                    ) {
                        Text("Coba Lagi")
                    }
                }
            }

            if (!loading && hasilPencarian.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Data hewan tidak ditemukan")
                    }
                }
            }

            items(
                items = hasilPencarian,
                key = { it.id }
            ) { hewan ->

                HewanCatalogCard(
                    hewan = hewan,
                    onClick = {
                        onDetailClick(hewan.id)
                    }
                )
            }
        }
    }

    if (dialogLogout) {
        AlertDialog(
            onDismissRequest = {
                dialogLogout = false
            },

            title = {
                Text("Konfirmasi Logout")
            },

            text = {
                Text("Apakah kamu yakin ingin keluar?")
            },

            confirmButton = {
                TextButton(
                    onClick = {
                        dialogLogout = false
                        onLogoutClick()
                    }
                ) {
                    Text("Keluar")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        dialogLogout = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun RingkasanItem(
    judul: String,
    jumlah: Int
) {
    Column(
        horizontalAlignment =
            Alignment.CenterHorizontally
    ) {
        Text(
            text = jumlah.toString(),
            fontSize = 27.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Text(
            text = judul,
            color = Color(0xFFDCEFE0),
            fontSize = 12.sp
        )
    }
}

@Composable
private fun HewanCatalogCard(
    hewan: Hewan,
    onClick: () -> Unit
) {
    val tersedia = hewan.status.equals(
        "tersedia", true
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),

        shape = RoundedCornerShape(14.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),

        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),

            verticalAlignment =
                Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(
                    id = getHewanImage(
                        hewan.nama,
                        hewan.jenis
                    )
                ),

                contentDescription = hewan.nama,

                modifier = Modifier
                    .size(94.dp)
                    .clip(RoundedCornerShape(10.dp)),

                contentScale = ContentScale.Crop
            )

            Spacer(Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    hewan.nama,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                Text(
                    hewan.jenis,
                    color = Color.Gray,
                    fontSize = 12.sp
                )

                Spacer(Modifier.height(5.dp))

                Text(
                    formatRupiah(hewan.harga),
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF145522),
                    fontSize = 14.sp
                )

                Spacer(Modifier.height(6.dp))

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(6.dp))
                        .background(
                            if (tersedia)
                                Color(0xFFE8F5E9)
                            else
                                Color(0xFFFFEBEE)
                        )
                        .padding(
                            horizontal = 9.dp,
                            vertical = 4.dp
                        )
                ) {
                    Text(
                        text = if (tersedia)
                            "Tersedia" else "Terjual",

                        color = if (tersedia)
                            Color(0xFF287A35)
                        else
                            Color(0xFFC62828),

                        fontSize = 11.sp
                    )
                }
            }

            Icon(
                Icons.Default.KeyboardArrowRight,
                contentDescription = "Lihat detail",
                tint = Color.Gray
            )
        }
    }
}
