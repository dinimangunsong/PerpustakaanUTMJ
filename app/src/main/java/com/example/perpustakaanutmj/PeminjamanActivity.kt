package com.example.perpustakaanutmj

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PeminjamanActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_peminjaman)

        val db = DatabaseHelper(this)
        db.writableDatabase

        val edtNama = findViewById<EditText>(R.id.edtNama)
        val edtAlamat = findViewById<EditText>(R.id.edtAlamat)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val txtData = findViewById<TextView>(R.id.txtData)

        // tampilkan data peminjam
        txtData.text = db.getAllPeminjam()

        btnSimpan.setOnClickListener {
            val nama = edtNama.text.toString()
            val alamat = edtAlamat.text.toString()

            if (nama.isEmpty() || alamat.isEmpty()) {
                Toast.makeText(this, "Semua field harus diisi", Toast.LENGTH_SHORT).show()
            } else {
                val success = db.insertPeminjam(nama, alamat)
                if (success) {
                    Toast.makeText(this, "Peminjam disimpan", Toast.LENGTH_SHORT).show()
                    edtNama.text.clear()
                    edtAlamat.text.clear()
                    txtData.text = db.getAllPeminjam()
                } else {
                    Toast.makeText(this, "Gagal menyimpan", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
