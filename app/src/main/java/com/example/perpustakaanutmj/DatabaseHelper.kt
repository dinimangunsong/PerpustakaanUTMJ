package com.example.perpustakaanutmj

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "perpustakaan.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL("""
            CREATE TABLE buku (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                judul TEXT,
                pengarang TEXT,
                stok INTEGER
            )
        """)

        db.execSQL("""
            CREATE TABLE peminjam (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT,
                alamat TEXT
            )
        """)

        db.execSQL("""
            CREATE TABLE pengembalian (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nama TEXT,
                judul TEXT,
                tanggal TEXT
            )
        """)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS buku")
        db.execSQL("DROP TABLE IF EXISTS peminjam")
        db.execSQL("DROP TABLE IF EXISTS pengembalian")
        onCreate(db)
    }

    // ===== BUKU =====
    fun insertBuku(judul: String, pengarang: String, stok: Int): Boolean {
        val values = ContentValues().apply {
            put("judul", judul)
            put("pengarang", pengarang)
            put("stok", stok)
        }
        return writableDatabase.insert("buku", null, values) != -1L
    }

    fun getAllBuku(): String {
        val cursor = readableDatabase.rawQuery("SELECT * FROM buku", null)
        val sb = StringBuilder()
        while (cursor.moveToNext()) {
            sb.append("ID: ${cursor.getInt(0)}\n")
            sb.append("Judul: ${cursor.getString(1)}\n")
            sb.append("Pengarang: ${cursor.getString(2)}\n")
            sb.append("Stok: ${cursor.getInt(3)}\n\n")
        }
        cursor.close()
        return sb.toString()
    }

    fun deleteBuku(id: Int): Int {
        return writableDatabase.delete("buku", "id=?", arrayOf(id.toString()))
    }

    // ===== PEMINJAM =====
    fun insertPeminjam(nama: String, alamat: String): Boolean {
        val values = ContentValues().apply {
            put("nama", nama)
            put("alamat", alamat)
        }
        return writableDatabase.insert("peminjam", null, values) != -1L
    }

    fun getAllPeminjam(): String {
        val cursor = readableDatabase.rawQuery("SELECT * FROM peminjam", null)
        val sb = StringBuilder()
        while (cursor.moveToNext()) {
            sb.append("ID: ${cursor.getInt(0)}\n")
            sb.append("Nama: ${cursor.getString(1)}\n")
            sb.append("Alamat: ${cursor.getString(2)}\n\n")
        }
        cursor.close()
        return sb.toString()
    }

    fun deletePeminjamById(id: Int): Boolean {
        return writableDatabase.delete("peminjam", "id=?", arrayOf(id.toString())) > 0
    }

    // ===== PENGEMBALIAN =====
    fun insertPengembalian(nama: String, judul: String, tanggal: String): Boolean {
        val values = ContentValues().apply {
            put("nama", nama)
            put("judul", judul)
            put("tanggal", tanggal)
        }
        return writableDatabase.insert("pengembalian", null, values) != -1L
    }

    fun getAllPengembalian(): String {
        val cursor = readableDatabase.rawQuery("SELECT * FROM pengembalian", null)
        val sb = StringBuilder()
        while (cursor.moveToNext()) {
            sb.append("ID: ${cursor.getInt(0)}\n")
            sb.append("Nama: ${cursor.getString(1)}\n")
            sb.append("Judul: ${cursor.getString(2)}\n")
            sb.append("Tanggal: ${cursor.getString(3)}\n\n")
        }
        cursor.close()
        return sb.toString()
    }
}
