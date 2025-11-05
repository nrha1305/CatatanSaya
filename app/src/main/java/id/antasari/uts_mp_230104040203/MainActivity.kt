package id.antasari.uts_mp_230104040203

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import id.antasari.uts_mp_230104040203.data.PrefHelper

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val pref = PrefHelper(this)

            NavHost(navController = navController, startDestination = "list") {

                composable("list") {
                    ListScreen(
                        onBuatBaru = { navController.navigate("form") },
                        onLihatTersimpan = { navController.navigate("saved") }
                    )
                }

                composable("form") {
                    FormCatatanScreen(
                        onSimpan = { judul, isi ->
                            pref.saveCatatan(judul, isi)
                            navController.popBackStack()
                        }
                    )
                }

                composable("saved") {
                    CatatanTersimpanScreen(
                        catatan = pref.loadCatatan(),
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
