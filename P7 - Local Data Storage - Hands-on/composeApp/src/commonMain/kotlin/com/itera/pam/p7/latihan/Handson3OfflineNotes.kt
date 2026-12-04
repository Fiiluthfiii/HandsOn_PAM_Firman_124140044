package com.itera.pam.p7.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p7.db.AppDatabase

@Composable
fun Handson3Screen(database: AppDatabase) {
    val repository = remember(database) { CatatanRepository(database) }
    val catatanList by repository.getAll().collectAsState(initial = emptyList())
    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Hands-on 3: Offline Notes")
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = judul,
            onValueChange = { judul = it },
            label = { Text("Judul") }
        )
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = isi,
            onValueChange = { isi = it },
            label = { Text("Isi") }
        )
        Button(
            onClick = {
                if (judul.isNotBlank() && isi.isNotBlank()) {
                    repository.tambah(judul.trim(), isi.trim())
                    judul = ""
                    isi = ""
                }
            },
            enabled = judul.isNotBlank() && isi.isNotBlank()
        ) {
            Text("Tambah")
        }
        LazyColumn(modifier = Modifier.fillMaxWidth().weight(1f)) {
            items(catatanList, key = { it.id }) { catatan ->
                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(catatan.judul)
                        Text(catatan.isi)
                    }
                    Button(onClick = { repository.hapus(catatan.id) }) {
                        Text("Hapus")
                    }
                }
            }
        }
    }
}
