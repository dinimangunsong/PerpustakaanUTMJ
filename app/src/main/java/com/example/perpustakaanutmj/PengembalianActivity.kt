package com.example.perpustakaanutmj

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class PengembalianActivity : AppCompatActivity() {

    lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pengembalian)

        db = DatabaseHelper(this)

        val edtNama = findViewById<EditText>(R.id.edtNamaPeminjam)
        val edtJudul = findViewById<EditText>(R.id.edtJudulBuku)
        val edtTanggal = findViewById<EditText>(R.id.edtTanggal)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)
        val txtData = findViewById<TextView>(R.id.txtData)

        txtData.text = db.getAllPengembalian()

        btnSimpan.setOnClickListener {

            val nama = edtNama.text.toString()
            val judul = edtJudul.text.toString()

            val tanggalKembali = SimpleDateFormat(
                "dd-MM-yyyy",
                Locale.getDefault()
            ).format(Date())

            db.insertPengembalian(nama, judul, tanggalKembali)
            txtData.text = db.getAllPengembalian()
        }

    }
}

