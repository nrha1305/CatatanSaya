package id.antasari.uts_mp_230104040203.data

import android.content.Context
import org.json.JSONObject

class PrefHelper(context: Context) {

    private val pref = context.getSharedPreferences("catatan_pref", Context.MODE_PRIVATE)

    fun saveCatatan(judul: String, isi: String) {
        val json = JSONObject()
        json.put("judul", judul)
        json.put("isi", isi)

        pref.edit().putString("catatan_terakhir", json.toString()).apply()
    }

    fun loadCatatan(): Pair<String, String>? {
        val jsonString = pref.getString("catatan_terakhir", null) ?: return null
        val json = JSONObject(jsonString)
        return Pair(json.getString("judul"), json.getString("isi"))
    }
}
