package id.antasari.uts_mp_230104040203

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ListScreen(onBuatBaru: () -> Unit, onLihatTersimpan: () -> Unit) {
    Column(Modifier.padding(16.dp)) {
        Text("Daftar Catatan (static)")
        Spacer(Modifier.height(20.dp))
        Button(onClick = onBuatBaru) { Text("Buat Catatan Baru") }
        Spacer(Modifier.height(10.dp))
        Button(onClick = onLihatTersimpan) { Text("Lihat Catatan Tersimpan") }
    }
}
