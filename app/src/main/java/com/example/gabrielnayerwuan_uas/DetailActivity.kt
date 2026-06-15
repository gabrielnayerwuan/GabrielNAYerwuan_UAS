package com.example.gabrielnayerwuan_uas

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvTitleDetail = findViewById<TextView>(R.id.tvTitleDetail)
        val tvDescDetail = findViewById<TextView>(R.id.tvDescDetail)
        // 📸 1. Tambahkan inisialisasi untuk ImageView Detail
        val imgDetail = findViewById<ImageView>(R.id.imgDetail)

        // Menangkap data lemparan dari halaman Home via Intent Explicit
        val judul = intent.getStringExtra("DATA_JUDUL")
        val deskripsi = intent.getStringExtra("DATA_DESKRIPSI")
        // 📸 2. Tangkap data ID gambar (default diatur 0 jika kosong)
        val gambar = intent.getIntExtra("DATA_GAMBAR", 0)

        tvTitleDetail.text = judul
        tvDescDetail.text = deskripsi

        // 📸 3. Pasang gambarnya ke ImageView jika ID gambar valid
        if (gambar != 0) {
            imgDetail.setImageResource(gambar)
        }
    }
}