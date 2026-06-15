package com.example.gabrielnayerwuan_uas

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {
    private lateinit var btnMaps: Button
    private lateinit var btnCamera: Button
    private lateinit var btnShare: Button
    private lateinit var btnSosmed: Button
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MyAdapter
    private lateinit var itemList: ArrayList<ItemModel>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Inisialisasi Toolbar manual agar teks nama proyek di kiri hilang total
        val toolbarHome = findViewById<androidx.appcompat.widget.Toolbar>(R.id.toolbarHome)
        setSupportActionBar(toolbarHome)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        btnMaps = findViewById(R.id.btnMaps)
        btnCamera = findViewById(R.id.btnCamera)
        btnShare = findViewById(R.id.btnShare)
        btnSosmed = findViewById(R.id.btnSosmed)

        // --- TUGAS 3: IMPLICIT INTENT ---
        btnMaps.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:0,0?q=Universitas+Sains+dan+Teknologi+Jayapura")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")

            if (mapIntent.resolveActivity(packageManager) != null) {
                startActivity(mapIntent)
            } else {
                val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=Universitas+Sains+dan+Teknologi+Jayapura"))
                startActivity(webIntent)
            }
        }

        btnCamera.setOnClickListener {
            val cameraIntent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivity(cameraIntent)
        }

        btnShare.setOnClickListener {
            val textIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Halo! Ini kiriman pesan dari aplikasiku.")
            }
            startActivity(Intent.createChooser(textIntent, "Bagikan lewat:"))
        }

        btnSosmed.setOnClickListener {
            val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.instagram.com"))
            startActivity(webIntent)
        }

        // --- TUGAS 5 & 6: RECYCLERVIEW ---
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        itemList = arrayListOf(
            ItemModel("Danau Sentani", "Danau vulkanik luas dengan 21 pulau kecil di tengahnya yang kaya budaya.", R.drawable.danau_sentani),
            ItemModel("Pantai Base-G", "Pantai berpasir putih lembut dengan air jernih, saksi sejarah Perang Dunia II.", R.drawable.pantai_baseg),
            ItemModel("Bukit Tungku Wiri", "Biasa disebut Bukit Teletubbies, menyajikan pemandangan Danau Sentani dari atas.", R.drawable.bukit_teletubbies),
            ItemModel("Jembatan Merah Youtefa", "Landmark megah berwarna merah menyala yang membentang indah di atas teluk.", R.drawable.jembatan_merah),
            ItemModel("Pantai Hamadi", "Pantai indah yang dekat dengan pusat kota, terkenal dengan pusat kuliner ikan bakar di malam hari.", R.drawable.pantai_hamadi)
        )

        adapter = MyAdapter(itemList) { item ->
            val detailIntent = Intent(this, DetailActivity::class.java).apply {
                putExtra("DATA_JUDUL", item.title)
                putExtra("DATA_DESKRIPSI", item.desc)
                putExtra("DATA_GAMBAR", item.imageRes)
            }
            startActivity(detailIntent)
        }
        recyclerView.adapter = adapter
    }

    // --- TUGAS 4: OPTIONS MENU (LOGOUT) ---
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.menu_logout) {
            FirebaseAuth.getInstance().signOut()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}