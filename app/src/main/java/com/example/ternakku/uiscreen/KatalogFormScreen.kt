package com.example.ternakku.uiscreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ternakku.model.Hewan
import com.example.ternakku.viewmodel.KatalogViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun KatalogFormScreen(
    vm: KatalogViewModel,
    id: Int?,
    onDone: () -> Unit,
    onBack: () -> Unit = onDone
) {
    val state by vm.state.collectAsState()
    var nama by remember { mutableStateOf("") }
    var jenis by remember { mutableStateOf("") }
    var tanggalLahir by remember { mutableStateOf("") }
    var harga by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var err by remember { mutableStateOf<String?>(null) }

    val dateRegex = remember { Regex("""\d{4}-\d{2}-\d{2}""") }

    LaunchedEffect(id) {
        if (id != null) vm.loadDetail(id)
    }

    LaunchedEffect(state.selected) {
        val h = state.selected
        if (id != null && h != null) {
            nama = h.nama
            jenis = h.jenis
            tanggalLahir = h.tanggalLahir?.take(10) ?: ""
            harga = h.harga.toString()
            status = h.status
        }
    }

    fun simpan() {
        if (nama.isBlank() || jenis.isBlank() || status.isBlank()) {
            err = "Nama, jenis, dan status wajib diisi"
            return
        }
        if (!dateRegex.matches(tanggalLahir.trim())) {
            err = "Tanggal lahir harus berformat yyyy-MM-dd"
            return
        }
        if (harga.isBlank()) {
            err = "Harga wajib diisi"
            return
        }
        err = null
        val data = Hewan(
            nama = nama.trim(),
            jenis = jenis.trim(),
            tanggalLahir = tanggalLahir.trim(),
            harga = harga.toLongOrNull() ?: 0L,
            status = status.trim()
        )
        vm.save(id, data, onDone)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (id == null) "Tambah Hewan" else "Edit Hewan") },
                navigationIcon = {
                    TextButton(onClick = onBack) { Text("Kembali") }
                }
            )
        }
    ) { pad ->
        Column(
            modifier = Modifier
                .padding(pad)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedTextField(
                value = nama,
                onValueChange = { nama = it },
                label = { Text("Nama") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = jenis,
                onValueChange = { jenis = it },
                label = { Text("Jenis") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = tanggalLahir,
                onValueChange = { tanggalLahir = it },
                label = { Text("Tanggal lahir") },
                placeholder = { Text("yyyy-MM-dd, contoh 2024-05-20") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = harga,
                onValueChange = { harga = it.filter { c -> c.isDigit() } },
                label = { Text("Harga") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = status,
                onValueChange = { status = it },
                label = { Text("Status") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            val pesan = err ?: state.error
            if (pesan != null) {
                Text(text = pesan, color = MaterialTheme.colorScheme.error)
            }

            Button(
                onClick = { simpan() },
                enabled = !state.loading,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (state.loading) "Menyimpan..." else "Simpan")
            }
        }
    }
}