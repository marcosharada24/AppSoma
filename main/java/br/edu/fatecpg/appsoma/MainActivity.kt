package br.edu.fatecpg.appsoma

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId", "SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val edtNum1 = findViewById<EditText>(R.id.edt_num1)
        val edtNum2 = findViewById<EditText>(R.id.edt_num2)
        val btnCalcSom = findViewById<Button>(R.id.btn_calc_som)
        val btnCalcSub = findViewById<Button>(R.id.btn_calc_sub)
        val btnCalcMul = findViewById<Button>(R.id.btn_calc_mul)
        val btnCalcDiv = findViewById<Button>(R.id.btn_calc_div)
        val txvResultado = findViewById<TextView>(R.id.txv_resultado)

        btnCalcSom.setOnClickListener {
            val valor1 = edtNum1.text.toString().toIntOrNull() ?: 0
            val valor2 = edtNum2.text.toString().toIntOrNull() ?: 0
            val resultado = valor1 + valor2
            txvResultado.text = "O resultado é: $resultado"
        }
        btnCalcSub.setOnClickListener {
            val valor1 = edtNum1.text.toString().toIntOrNull() ?: 0
            val valor2 = edtNum2.text.toString().toIntOrNull() ?: 0
            val resultado = valor1 - valor2
            txvResultado.text = "O resultado é: $resultado"
        }
        btnCalcMul.setOnClickListener {
            val valor1 = edtNum1.text.toString().toIntOrNull() ?: 0
            val valor2 = edtNum2.text.toString().toIntOrNull() ?: 0
            val resultado = valor1 * valor2
            txvResultado.text = "O resultado é: $resultado"
        }
        btnCalcDiv.setOnClickListener {
            val valor1 = edtNum1.text.toString().toIntOrNull() ?: 0
            val valor2 = edtNum2.text.toString().toIntOrNull() ?: 0
            val resultado = valor1 / valor2
            txvResultado.text = "O resultado é: $resultado"
        }
    }
}

