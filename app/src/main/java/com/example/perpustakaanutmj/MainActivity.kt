package com.example.perpustakaanutmj

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val cardBuku = findViewById<MaterialCardView>(R.id.cardBuku)
        val cardPeminjam = findViewById<MaterialCardView>(R.id.cardPeminjam)
        val cardPinjam = findViewById<MaterialCardView>(R.id.cardPinjam)
        val cardKembali = findViewById<MaterialCardView>(R.id.cardKembali)
        val cardAbout = findViewById<MaterialCardView>(R.id.cardAbout)
        val cardLogout = findViewById<MaterialCardView>(R.id.cardLogout)

        cardBuku.setOnClickListener {
            startActivity(Intent(this, BukuActivity::class.java))
        }

        cardPeminjam.setOnClickListener {
            startActivity(Intent(this, PeminjamActivity::class.java))
        }

        cardPinjam.setOnClickListener {
            startActivity(Intent(this, PeminjamanActivity::class.java))
        }

        cardKembali.setOnClickListener {
            startActivity(Intent(this, PengembalianActivity::class.java))
        }

        cardAbout.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        cardLogout.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}
