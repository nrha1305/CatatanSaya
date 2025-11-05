package id.antasari.uts_mp_230104040203

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CatatanTersimpanScreen(catatan: Pair<String, String>?, onBack: () -> Unit) {

    Column(Modifier.padding(16.dp)) {
        if (catatan == null) {
            Text("Belum ada catatan yang disimpan")
        } else {
            Text("Judul: ${catatan.first}")
            Spacer(Modifier.height(10.dp))
            Text("Isi Catatan:\n${catatan.second}")
        }
        Spacer(Modifier.height(20.dp))
        Button(onClick = onBack) { Text("Kembali") }
    }
}
