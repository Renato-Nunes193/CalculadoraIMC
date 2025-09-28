package com.example.calculadoraimc

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var editPeso: EditText
    private lateinit var editAltura: EditText
    private lateinit var btnCalcular: Button
    private lateinit var textResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editPeso = findViewById(R.id.editPeso)
        editAltura = findViewById(R.id.editAltura)
        btnCalcular = findViewById(R.id.btnCalcular)
        textResultado = findViewById(R.id.textResultado)

        btnCalcular.setOnClickListener {
            val pesoStr = editPeso.text.toString()
            val alturaStr = editAltura.text.toString()

            if (pesoStr.isBlank() || alturaStr.isBlank()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            try {
                val peso = pesoStr.toFloat()
                val altura = alturaStr.toFloat()

                if (peso <= 0f || altura <= 0f) {
                    Toast.makeText(this, "Valores devem ser maiores que zero", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val imc = peso / (altura * altura)
                val classificacao = classificarIMC(imc)

                val resultado = "IMC: %.2f\nClassificação: %s".format(imc, classificacao)
                textResultado.text = resultado

            } catch (_: NumberFormatException) {
                Toast.makeText(this, "Insira valores válidos (números)", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun classificarIMC(imc: Float): String {
        return when {
            imc < 18.5f -> "Abaixo do peso"
            imc < 24.9f -> "Peso normal"
            imc < 29.9f -> "Sobrepeso"
            imc < 34.9f -> "Obesidade grau I"
            imc < 39.9f -> "Obesidade grau II"
            else -> "Obesidade grau III"
        }
    }
}
