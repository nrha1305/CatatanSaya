package id.antasari.uts_mp_230104040203

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FormCatatanScreen(onSimpan: (String, String) -> Unit) {

    var judul by remember { mutableStateOf("") }
    var isi by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        TextField(value = judul, onValueChange = { judul = it }, label = { Text("Judul") })
        Spacer(Modifier.height(10.dp))
        TextField(
            value = isi, onValueChange = { isi = it },
            label = { Text("Isi Catatan") }, modifier = Modifier.height(150.dp)
        )
        Spacer(Modifier.height(20.dp))
        Button(onClick = { onSimpan(judul, isi) }) {
            Text("Simpan Catatan")
        }
    }
}
