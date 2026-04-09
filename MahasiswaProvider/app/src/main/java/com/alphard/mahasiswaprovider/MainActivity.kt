package com.alphard.mahasiswaprovider

import android.content.ContentValues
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

        val tvDisplay = findViewById<TextView>(R.id.tvDisplay)
        val btnInsert = findViewById<Button>(R.id.btnInsert)
        val btnLoad = findViewById<Button>(R.id.btnLoad)

        // Fitur Tambah Mahasiswa [cite: 647]
        btnInsert.setOnClickListener {
            val values = ContentValues().apply {
                put("nama", "Alphard Bintang")
                put("nim", "105223014")
                put("prodi", "Ilmu Komputer")
                put("semester", 4)
                put("ipk", 3.90)
            }
            contentResolver.insert(CONTENT_URI, values)
        }
        // Fitur Tampilkan Daftar
        btnLoad.setOnClickListener {
            contentResolver.query(CONTENT_URI, null, null, null, "nama ASC")?.use { cursor ->
                val sb = StringBuilder()
                while (cursor.moveToNext()) {
                    val nama = cursor.getString(cursor.getColumnIndexOrThrow("nama"))
                    val nim = cursor.getString(cursor.getColumnIndexOrThrow("nim"))
                    sb.append("🎓 $nama ($nim)\n")
                }
                tvDisplay.text = if (sb.isEmpty()) "Provider Kosong" else sb.toString()
            }
        }
    }
}