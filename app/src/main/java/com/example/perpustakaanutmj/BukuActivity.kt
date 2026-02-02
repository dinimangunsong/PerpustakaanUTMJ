package com.example.perpustakaanutmj

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BukuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_buku)

        val db = DatabaseHelper(this)

        val edtJudul = findViewById<EditText>(R.id.edtJudul)
        val edtPengarang = findViewById<EditText>(R.id.edtPengarang)
        val edtStok = findViewById<EditText>(R.id.edtStok)
        val edtIdHapus = findViewById<EditText>(R.id.edtIdHapus)
        val txtData = findViewById<TextView>(R.id.txtData)

        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val btnHapus = findViewById<Button>(R.id.btnHapus)

        // Tampilkan data awal
        txtData.text = db.getAllBuku()

        // ===== SIMPAN BUKU =====
        btnSimpan.setOnClickListener {
            val judul = edtJudul.text.toString()
            val pengarang = edtPengarang.text.toString()
            val stokText = edtStok.text.toString()

            if (judul.isEmpty() || pengarang.isEmpty() || stokText.isEmpty()) {
                Toast.makeText(this, "Semua data harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sukses = db.insertBuku(judul, pengarang, stokText.toInt())

            if (sukses) {
                Toast.makeText(this, "Buku berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                txtData.text = db.getAllBuku()

                edtJudul.text.clear()
                edtPengarang.text.clear()
                edtStok.text.clear()
            }
        }

        // ===== HAPUS BUKU BERDASARKAN ID =====
        btnHapus.setOnClickListener {
            val idText = edtIdHapus.text.toString()

            if (idText.isEmpty()) {
                Toast.makeText(this, "Masukkan ID Buku", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = db.deleteBuku(idText.toInt())

            if (result > 0) {
                Toast.makeText(this, "Buku berhasil dihapus", Toast.LENGTH_SHORT).show()
                txtData.text = db.getAllBuku()
                edtIdHapus.text.clear()
            } else {
                Toast.makeText(this, "ID tidak ditemukan", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
