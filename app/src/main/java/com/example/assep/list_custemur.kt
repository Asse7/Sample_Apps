package com.example.assep

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class list_custemur : AppCompatActivity() {

    // Penampung sementara (bisa nanti diganti pakai RecyclerView)
    private val customerList = mutableListOf<String>()

    // Launcher untuk menerima hasil dari CreateCustomer
    private val createCustomerLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            val name = data?.getStringExtra("name") ?: ""
            val email = data?.getStringExtra("email") ?: ""
            val phone = data?.getStringExtra("phone") ?: ""
            val address = data?.getStringExtra("address") ?: ""

            // Simpan ke list
            val customerData = "$name | $email | $phone | $address"
            customerList.add(customerData)

            // Update tampilan sementara
            updateCustomerListView()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list_custemur)

        val btnAddCustomer = findViewById<Button>(R.id.btnAddCustomer)
        btnAddCustomer.setOnClickListener {
            val intent = Intent(this, create_customer::class.java)
            createCustomerLauncher.launch(intent)
        }

        updateCustomerListView()
    }

    private fun updateCustomerListView() {
        val textViewList = findViewById<TextView>(R.id.txtCustomerList)
        textViewList.text = customerList.joinToString("\n")
    }
}
