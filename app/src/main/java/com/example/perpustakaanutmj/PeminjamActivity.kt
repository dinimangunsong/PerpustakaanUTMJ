package com.example.perpustakaanutmj

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PeminjamActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_peminjam)

        val db = DatabaseHelper(this)

        val edtNama = findViewById<EditText>(R.id.edtNama)
        val edtAlamat = findViewById<EditText>(R.id.edtAlamat)
        val edtIdHapus = findViewById<EditText>(R.id.edtIdHapus)

        val btnSimpan = findViewById<Button>(R.id.btnSimpanPeminjam)
        val btnHapus = findViewById<Button>(R.id.btnHapus)

        val txtData = findViewById<TextView>(R.id.txtDataPeminjam)

        // tampilkan data awal
        txtData.text = db.getAllPeminjam()

        // ===== SIMPAN =====
        btnSimpan.setOnClickListener {
            val nama = edtNama.text.toString()
            val alamat = edtAlamat.text.toString()

            if (nama.isEmpty() || alamat.isEmpty()) {
                Toast.makeText(this, "Semua data harus diisi", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            db.insertPeminjam(nama, alamat)
            Toast.makeText(this, "Peminjam ditambahkan", Toast.LENGTH_SHORT).show()

            txtData.text = db.getAllPeminjam()
            edtNama.text.clear()
            edtAlamat.text.clear()
        }

        // ===== HAPUS BY ID =====
        btnHapus.setOnClickListener {
            val idText = edtIdHapus.text.toString()

            if (idText.isEmpty()) {
                Toast.makeText(this, "Masukkan ID Peminjam", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val sukses = db.deletePeminjamById(idText.toInt())

            if (sukses) {
                Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                txtData.text = db.getAllPeminjam()
                edtIdHapus.text.clear()
            } else {
                Toast.makeText(this, "ID tidak ditemukan", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
