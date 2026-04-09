package com.alphard.mahasiswaconsumer

import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val CONTENT_URI = Uri.parse("content://com.alphard.mahasiswaprovider/mahasiswa")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAmbilData = findViewById<Button>(R.id.btnAmbilData)
        val tvDisplay = findViewById<TextView>(R.id.tvDisplay)
        val tvStatus = findViewById<TextView>(R.id.tvStatus)

        btnAmbilData.setOnClickListener {
            try {
                contentResolver.query(CONTENT_URI, null, null, null, null)?.use { cursor ->
                    val sb = StringBuilder()

                    if (cursor.count > 0) {
                        while (cursor.moveToNext()) {
                            val nama = cursor.getString(cursor.getColumnIndexOrThrow("nama"))
                            val nim = cursor.getString(cursor.getColumnIndexOrThrow("nim"))
                            val prodi = cursor.getString(cursor.getColumnIndexOrThrow("prodi"))
                            sb.append(" $nama\nNIM: $nim | Prodi: $prodi\n\n")
                        }
                        tvDisplay.text = sb.toString()
                        tvStatus.text = "Status: Berhasil mengambil ${cursor.count} data."
                    } else {
                        tvDisplay.text = "Database di Provider masih kosong."
                        tvStatus.text = "Status: Provider terhubung, tapi tidak ada data."
                    }
                }
            } catch (e: Exception) {
                tvDisplay.text = "Gagal terhubung ke Provider: ${e.message}"
                tvStatus.text = "Status: Error koneksi."
            }
        }
    }
}