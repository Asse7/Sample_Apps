package com.example.assep

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class create_customer : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_customer)

        val nameEdit = findViewById<EditText>(R.id.editTextName)
        val emailEdit = findViewById<EditText>(R.id.editTextEmail)
        val phoneEdit = findViewById<EditText>(R.id.editTextPhone)
        val addressEdit = findViewById<EditText>(R.id.editTextAddress)
        val btnSave = findViewById<Button>(R.id.buttonSave)

        btnSave.setOnClickListener {
            val name = nameEdit.text.toString()
            val email = emailEdit.text.toString()
            val phone = phoneEdit.text.toString()
            val address = addressEdit.text.toString()

            // Simpan data ke Intent untuk dikirim balik
            val resultIntent = Intent()
            resultIntent.putExtra("name", name)
            resultIntent.putExtra("email", email)
            resultIntent.putExtra("phone", phone)
            resultIntent.putExtra("address", address)

            setResult(Activity.RESULT_OK, resultIntent)
            finish() // Kembali ke List Customer
        }
    }
}
