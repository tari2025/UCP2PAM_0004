
package com.example.ternak.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    hewan: Hewan,
    loading: Boolean = false,
    error: String = "",
    onBackClick: () -> Unit,
    onBuyClick: () -> Unit,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit
) {
    val hijau = Color(0xFF287A35)
    val merah = Color(0xFFC62828)

    val tersedia = hewan.status.equals(
        "tersedia", true
    )

    var dialogTerjual by remember {
        mutableStateOf(false)
    }

    var dialogHapus by remember {
        mutableStateOf(false)
    }

    Scaffold(
        containerColor = Color(0xFFF6F8F5),

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Detail Hewan",
                        fontWeight = FontWeight.Bold
                    )
                },

                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White
                )
            )
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(16.dp)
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
                    .fillMaxWidth()
                    .height(240.dp)
                    .clip(RoundedCornerShape(18.dp)),

                contentScale = ContentScale.Crop
            )

            Card(
                modifier = Modifier.fillMaxWidth(),

                shape = RoundedCornerShape(16.dp),

                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        verticalAlignment =
                            Alignment.CenterVertically
                    ) {
                        Text(
                            text = hewan.nama,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )

                        Surface(
                            shape = RoundedCornerShape(8.dp),

                            color = if (tersedia)
                                Color(0xFFE8F5E9)
                            else
                                Color(0xFFFFEBEE)
                        ) {
                            Text(
                                text = if (tersedia)
                                    "Tersedia" else "Terjual",

                                color = if (tersedia)
                                    hijau else merah,

                                modifier = Modifier.padding(8.dp),
                                fontSize = 12.sp
                            )
                        }
                    }

                    Spacer(Modifier.height(12.dp))

                    Text(
                        text = formatRupiah(hewan.harga),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = merah
                    )

                    Spacer(Modifier.height(20.dp))

                    HorizontalDivider()

                    Spacer(Modifier.height(16.dp))

                    Text(
                        "Informasi Hewan",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(16.dp))

                    InformasiHewan(
                        "Jenis Hewan",
                        hewan.jenis
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(
                            vertical = 12.dp
                        )
                    )

                    InformasiHewan(
                        "Tanggal Lahir",
                        hewan.tanggal_lahir ?: "-"
                    )

                    HorizontalDivider(
                        modifier = Modifier.padding(
                            vertical = 12.dp
                        )
                    )

                    InformasiHewan(
                        "Status",
                        if (tersedia)
                            "Tersedia" else "Terjual"
                    )
                }
            }

            if (error.isNotBlank()) {
                Text(
                    text = error,
                    color = merah
                )
            }

            Button(
                onClick = {
                    dialogTerjual = true
                },

                enabled = tersedia && !loading,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),

                shape = RoundedCornerShape(12.dp),

                colors = ButtonDefaults.buttonColors(
                    containerColor = hijau
                )
            ) {
                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        color = Color.White,
                        strokeWidth = 2.dp
                    )
                } else {
                    Icon(
                        Icons.Default.CheckCircle,
                        contentDescription = null
                    )

                    Spacer(Modifier.width(8.dp))

                    Text(
                        if (tersedia)
                            "Tandai Terjual"
                        else
                            "Sudah Terjual"
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onEditClick,
                    enabled = !loading,

                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),

                    shape = RoundedCornerShape(12.dp),

                    colors = ButtonDefaults
                        .outlinedButtonColors(
                            contentColor = hijau
                        )
                ) {
                    Icon(
                        Icons.Default.Edit,
                        contentDescription = null
                    )

                    Spacer(Modifier.width(8.dp))

                    Text("Edit")
                }

                OutlinedButton(
                    onClick = {
                        dialogHapus = true
                    },

                    enabled = !loading,

                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp),

                    shape = RoundedCornerShape(12.dp),

                    colors = ButtonDefaults
                        .outlinedButtonColors(
                            contentColor = merah
                        )
                ) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = null
                    )

                    Spacer(Modifier.width(8.dp))

                    Text("Hapus")
                }
            }
        }
    }

    if (dialogTerjual) {
        AlertDialog(
            onDismissRequest = {
                dialogTerjual = false
            },

            title = {
                Text("Konfirmasi Status")
            },

            text = {
                Text(
                    "Tandai ${hewan.nama} sebagai hewan terjual?"
                )
            },

            confirmButton = {
                Button(
                    onClick = {
                        dialogTerjual = false
                        onBuyClick()
                    }
                ) {
                    Text("Ya, Terjual")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        dialogTerjual = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }

    if (dialogHapus) {
        AlertDialog(
            onDismissRequest = {
                dialogHapus = false
            },

            title = {
                Text("Hapus Hewan")
            },

            text = {
                Text(
                    "Yakin ingin menghapus ${hewan.nama} dari katalog?"
                )
            },

            confirmButton = {
                Button(
                    onClick = {
                        dialogHapus = false
                        onDeleteClick()
                    },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = merah
                    )
                ) {
                    Text("Hapus")
                }
            },

            dismissButton = {
                TextButton(
                    onClick = {
                        dialogHapus = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}

@Composable
private fun InformasiHewan(
    label: String,
    nilai: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),

        horizontalArrangement =
            Arrangement.SpaceBetween,

        verticalAlignment =
            Alignment.CenterVertically
    ) {
        Text(
            text = label,
            color = Color.Gray,
            fontSize = 14.sp
        )

        Text(
            text = nilai,
            fontWeight = FontWeight.Medium,
            fontSize = 14.sp
        )
    }
}
