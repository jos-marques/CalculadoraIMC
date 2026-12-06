package com.example.calculadoraimc

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar
import kotlin.math.pow

class Result : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_result)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //get dados pagina anterior
        val pesoValor = intent.getDoubleExtra("PESO", 0.0)
        val alturaValor = intent.getDoubleExtra("ALTURA", 0.0)

        //calcular IMC
        val resultIMC = pesoValor / alturaValor.pow(2)

        //get dados da view
        val tvImcResult = findViewById<TextView>(R.id.tvImcResult)
        val tvClassificacao = findViewById<TextView>(R.id.tvClassificacao)
        val toolbarResult = findViewById<MaterialToolbar>(R.id.toolbarResult)
        val btnCalcNovamente = findViewById<Button>(R.id.btnCalcularNovamente)

        setSupportActionBar(toolbarResult)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)


        tvImcResult.text = String.format("%.2f", resultIMC)

        var classificacao = ""
        when {
            resultIMC < 18.5 -> classificacao = "ABAIXO DO PESO"
            resultIMC in 18.5..24.9 -> classificacao = "NORMAL"
            resultIMC in 25.0..29.9 -> classificacao = "SOPREPESO"
            resultIMC >= 30.0 -> classificacao = "OBESIDADE"
        }

        tvClassificacao.text = classificacao


        btnCalcNovamente.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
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