package com.example.tugas2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.ceil

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputTotalJam = findViewById<EditText>(R.id.inputTotalJam)
        val inputJamPerHari = findViewById<EditText>(R.id.inputJamPerHari)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val teksHasil = findViewById<TextView>(R.id.teksHasil)

        btnHitung.setOnClickListener {
            val totalJamStr = inputTotalJam.text.toString()
            val jamPerHariStr = inputJamPerHari.text.toString()

            if (totalJamStr.isNotEmpty() && jamPerHariStr.isNotEmpty()) {
                val totalJam = totalJamStr.toDouble()
                val jamPerHari = jamPerHariStr.toDouble()

                if (jamPerHari > 0) {
                    val estimasiHari = ceil(totalJam / jamPerHari).toInt()
                    teksHasil.text = "Kamu butuh sekitar $estimasiHari hari untuk menamatkan game ini"
                } else {
                    Toast.makeText(this, "Jam main per hari harus lebih dari 0", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Tolong isi kedua kolom terlebih dahulu", Toast.LENGTH_SHORT).show()
            }
        }
    }
}