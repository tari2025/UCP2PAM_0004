
package com.example.ternak.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ternak.model.Hewan
import com.example.ternak.model.HewanRequest
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HewanFormScreen(
    hewan: Hewan? = null,
    loading: Boolean = false,
    error: String = "",
    onBackClick: () -> Unit,
    onSaveClick: (HewanRequest) -> Unit
) {
    val hijau = Color(0xFF287A35)
    val hijauGelap = Color(0xFF145522)
    val background = Color(0xFFF7F9F6)

    val modeEdit = hewan != null

    var nama by rememberSaveable(hewan?.id) {
        mutableStateOf(hewan?.nama ?: "")
    }

    var jenis by rememberSaveable(hewan?.id) {
        mutableStateOf(hewan?.jenis ?: "")
    }

    var tanggalLahir by rememberSaveable(hewan?.id) {
        mutableStateOf(hewan?.tanggal_lahir ?: "")
    }

    var harga by rememberSaveable(hewan?.id) {
        mutableStateOf(hewan?.harga?.toString() ?: "")
    }

    var status by rememberSaveable(hewan?.id) {
        mutableStateOf(hewan?.status ?: "tersedia")
    }

    var dropdownExpanded by remember {
        mutableStateOf(false)
    }

    var showDatePicker by remember {
        mutableStateOf(false)
    }

    var errorForm by remember {
        mutableStateOf("")
    }

    val daftarJenis = (
            listOf(
                "Sapi",
                "Kambing",
                "Domba",
                "Ayam",
                "Bebek",
                "Kelinci",
                "Burung",
                "Kerbau",
                "Kucing",
                "Anjing",
                "Hamster",
                "Lainnya"
            ) + listOfNotNull(hewan?.jenis)
            ).distinct()

    val formatApi = remember {
        SimpleDateFormat(
            "yyyy-MM-dd",
            Locale.US
        ).apply {
            timeZone = TimeZone.getTimeZone("UTC")
            isLenient = false
        }
    }

    val formatTampilan = remember {
        SimpleDateFormat(
            "dd MMMM yyyy",
            Locale("id", "ID")
        ).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }
    }

    val tanggalTampilan = remember(tanggalLahir) {
        if (tanggalLahir.isBlank()) {
            ""
        } else {
            runCatching {
                formatApi.parse(tanggalLahir)?.let {
                    formatTampilan.format(it)
                } ?: tanggalLahir
            }.getOrDefault(tanggalLahir)
        }
    }

    val warnaField = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = hijau,
        focusedLabelColor = hijau,
        cursorColor = hijau,
        unfocusedBorderColor = Color(0xFFD0D7D0),
        focusedContainerColor = Color.White,
        unfocusedContainerColor = Color.White
    )

    Scaffold(
        containerColor = background,

        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (modeEdit)
                            "Edit Hewan"
                        else
                            "Tambah Hewan",

                        color = hijauGelap,
                        fontWeight = FontWeight.Bold
                    )
                },

                navigationIcon = {
                    IconButton(
                        onClick = onBackClick
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Kembali",
                            tint = hijauGelap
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
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),

            verticalArrangement =
                Arrangement.spacedBy(14.dp)
        ) {

            Text(
                text = if (modeEdit)
                    "Perbarui informasi hewan"
                else
                    "Lengkapi informasi hewan baru",

                color = Color.Gray,
                fontSize = 14.sp
            )

            // Preview foto hewan
            if (jenis.isNotBlank()) {

                Image(
                    painter = painterResource(
                        id = getHewanImage(nama, jenis)
                    ),

                    contentDescription = "Foto hewan",

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                        .clip(RoundedCornerShape(16.dp)),

                    contentScale = ContentScale.Crop
                )

            } else {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(190.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(Color(0xFFE8F5E9)),

                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment =
                            Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Default.Image,
                            contentDescription = null,
                            tint = hijau,
                            modifier = Modifier.size(52.dp)
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            "Pilih jenis hewan",
                            color = hijau
                        )
                    }
                }
            }

            Text(
                "Foto otomatis berdasarkan jenis hewan",
                fontSize = 12.sp,
                color = Color.Gray,

                modifier = Modifier.align(
                    Alignment.CenterHorizontally
                )
            )

            // Nama hewan
            OutlinedTextField(
                value = nama,

                onValueChange = {
                    nama = it
                    errorForm = ""
                },

                label = {
                    Text("Nama Hewan")
                },

                placeholder = {
                    Text("Contoh: Sapi Limousin")
                },

                leadingIcon = {
                    Icon(
                        Icons.Default.Pets,
                        contentDescription = null,
                        tint = hijau
                    )
                },

                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                enabled = !loading,
                shape = RoundedCornerShape(12.dp),
                colors = warnaField
            )

            // Dropdown jenis hewan
            ExposedDropdownMenuBox(
                expanded = dropdownExpanded,

                onExpandedChange = {
                    if (!loading) {
                        dropdownExpanded =
                            !dropdownExpanded
                    }
                }
            ) {

                OutlinedTextField(
                    value = jenis,
                    onValueChange = {},
                    readOnly = true,

                    label = {
                        Text("Jenis Hewan")
                    },

                    placeholder = {
                        Text("Pilih jenis hewan")
                    },

                    trailingIcon = {
                        ExposedDropdownMenuDefaults
                            .TrailingIcon(
                                expanded = dropdownExpanded
                            )
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(
                            ExposedDropdownMenuAnchorType
                                .PrimaryNotEditable
                        ),

                    shape = RoundedCornerShape(12.dp),
                    colors = warnaField,
                    enabled = !loading
                )

                ExposedDropdownMenu(
                    expanded = dropdownExpanded,

                    onDismissRequest = {
                        dropdownExpanded = false
                    }
                ) {

                    daftarJenis.forEach { pilihan ->

                        DropdownMenuItem(
                            text = {
                                Text(pilihan)
                            },

                            onClick = {
                                jenis = pilihan
                                dropdownExpanded = false
                                errorForm = ""
                            }
                        )
                    }
                }
            }

            // Tanggal lahir
            OutlinedTextField(
                value = tanggalTampilan,
                onValueChange = {},
                readOnly = true,

                label = {
                    Text("Tanggal Lahir")
                },

                placeholder = {
                    Text("Pilih tanggal lahir")
                },

                leadingIcon = {
                    IconButton(
                        onClick = {
                            showDatePicker = true
                        },
                        enabled = !loading
                    ) {
                        Icon(
                            Icons.Default.DateRange,
                            contentDescription = "Pilih tanggal",
                            tint = hijau
                        )
                    }
                },

                trailingIcon = {
                    if (tanggalLahir.isNotBlank()) {
                        IconButton(
                            onClick = {
                                tanggalLahir = ""
                                errorForm = ""
                            },
                            enabled = !loading
                        ) {
                            Icon(
                                Icons.Default.Close,
                                contentDescription = "Hapus tanggal"
                            )
                        }
                    }
                },

                supportingText = {
                    Text("Opsional, tekan ikon kalender")
                },

                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = warnaField
            )

            // Harga
            OutlinedTextField(
                value = harga,

                onValueChange = {
                    harga = it.filter { char ->
                        char in '0'..'9'
                    }
                    errorForm = ""
                },

                label = {
                    Text("Harga Hewan")
                },

                placeholder = {
                    Text("Masukkan harga")
                },

                prefix = {
                    Text("Rp ")
                },

                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),

                supportingText = {
                    harga.toIntOrNull()?.let {
                        Text(formatRupiah(it))
                    }
                },

                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                enabled = !loading,
                shape = RoundedCornerShape(12.dp),
                colors = warnaField
            )

            // Status hewan
            Text(
                "Status Hewan",
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp
            )

            Row(
                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement =
                    Arrangement.spacedBy(12.dp)
            ) {

                listOf(
                    "tersedia",
                    "terjual"
                ).forEach { pilihan ->

                    val dipilih = status == pilihan

                    FilterChip(
                        selected = dipilih,

                        onClick = {
                            status = pilihan
                        },

                        enabled = !loading,

                        label = {
                            Text(
                                if (pilihan == "tersedia")
                                    "Tersedia"
                                else
                                    "Terjual"
                            )
                        },

                        leadingIcon = {
                            if (dipilih) {
                                Icon(
                                    Icons.Default.Check,
                                    contentDescription = null
                                )
                            }
                        },

                        colors = FilterChipDefaults
                            .filterChipColors(
                                selectedContainerColor =
                                    if (pilihan == "tersedia")
                                        hijau
                                    else
                                        Color(0xFFC62828),

                                selectedLabelColor =
                                    Color.White,

                                selectedLeadingIconColor =
                                    Color.White
                            )
                    )
                }
            }

            // Pesan error
            if (errorForm.isNotBlank()) {
                Text(
                    text = errorForm,
                    color = Color.Red,
                    fontSize = 13.sp
                )
            }

            if (error.isNotBlank()) {
                Text(
                    text = error,
                    color = Color.Red,
                    fontSize = 13.sp
                )
            }

            Spacer(Modifier.height(6.dp))

            // Tombol simpan
            Button(
                onClick = {

                    val hargaInt = harga.toIntOrNull()

                    when {

                        nama.isBlank() -> {
                            errorForm =
                                "Nama hewan wajib diisi"
                        }

                        jenis.isBlank() -> {
                            errorForm =
                                "Jenis hewan wajib dipilih"
                        }

                        hargaInt == null ||
                                hargaInt <= 0 -> {
                            errorForm =
                                "Harga hewan tidak valid"
                        }

                        else -> {

                            errorForm = ""

                            onSaveClick(
                                HewanRequest(
                                    nama = nama.trim(),
                                    jenis = jenis,
                                    tanggal_lahir =
                                        tanggalLahir.ifBlank {
                                            null
                                        },
                                    harga = hargaInt,
                                    status = status
                                )
                            )
                        }
                    }
                },

                enabled = !loading,

                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),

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
                        Icons.Default.Save,
                        contentDescription = null
                    )

                    Spacer(Modifier.width(8.dp))

                    Text(
                        text = if (modeEdit)
                            "Simpan Perubahan"
                        else
                            "Simpan Hewan",

                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp
                    )
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }

    // Kalender tanggal lahir
    if (showDatePicker) {

        val tanggalAwal = runCatching {
            formatApi.parse(tanggalLahir)?.time
        }.getOrNull()

        val hariIni = System.currentTimeMillis()

        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = tanggalAwal,

            selectableDates = object : SelectableDates {

                override fun isSelectableDate(
                    utcTimeMillis: Long
                ): Boolean {
                    return utcTimeMillis <= hariIni
                }
            }
        )

        DatePickerDialog(
            onDismissRequest = {
                showDatePicker = false
            },

            confirmButton = {

                TextButton(
                    enabled =
                        datePickerState.selectedDateMillis != null,

                    onClick = {

                        datePickerState
                            .selectedDateMillis
                            ?.let { millis ->

                                tanggalLahir =
                                    formatApi.format(
                                        java.util.Date(millis)
                                    )
                            }

                        errorForm = ""
                        showDatePicker = false
                    }
                ) {
                    Text(
                        "Pilih",
                        color = hijau
                    )
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showDatePicker = false
                    }
                ) {
                    Text("Batal")
                }
            }
        ) {

            DatePicker(
                state = datePickerState,

                colors = DatePickerDefaults.colors(
                    selectedDayContainerColor = hijau,
                    todayContentColor = hijau,
                    todayDateBorderColor = hijau
                )
            )
        }
    }
}
