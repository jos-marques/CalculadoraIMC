package com.example.calculadoraimc

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }



        //findviewbyid
        val edtPeso = findViewById<EditText>(R.id.edtPeso)
        val edtAltura = findViewById<EditText>(R.id.edtAltura)
        val btnCalcular =findViewById<Button>(R.id.btn_calcular)
        val toolbarMain = findViewById<MaterialToolbar>(R.id.toolbarMain)

        //setup toolbar
        setSupportActionBar(toolbarMain)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)


        btnCalcular.setOnClickListener {
            val altura = edtAltura.text.toString().toDoubleOrNull()
            val peso = edtPeso.text.toString().toDoubleOrNull()
            val intent = Intent(this, Result::class.java)

            if(peso == null || peso == 0.0) {
                edtPeso.error = "Introduza um peso válido, maior que zero"
                return@setOnClickListener

            }

            if(altura == null || altura == 0.0) {
                edtAltura.error = "Introduza uma altura válida, maior que zero"
                return@setOnClickListener

            }

            intent.putExtra("PESO", peso)
            intent.putExtra("ALTURA", altura)
            startActivity(intent)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}