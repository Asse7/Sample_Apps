package com.example.assep

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Pastikan ini sesuai nama file XML kamu

        val tombolLogin = findViewById<Button>(R.id.tombol)

        tombolLogin.setOnClickListener {
            val intent = Intent(this, list_custemur::class.java)
            startActivity(intent)
        }
    }
}
