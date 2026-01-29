package edu.mx.itesca.operaciones

import android.os.Bundle
import android.widget.EditText
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Instanciar objetos
        val lado1 = findViewById<EditText>(R.id.etNum1)
        val lado2 = findViewById<EditText>(R.id.etNum2)
        val lado3 = findViewById<EditText>(R.id.etNum3)
        val tipo = findViewById<TextView>(R.id.tvTipo)
        val verificar = findViewById<Button>(R.id.btnCalcular)

        // Evento click del botón
        verificar.setOnClickListener {

            val A = lado1.text.toString().toDoubleOrNull()
            val B = lado2.text.toString().toDoubleOrNull()
            val C = lado3.text.toString().toDoubleOrNull()

            // Validar nulos o vacíos
            if (A == null || B == null || C == null) {
                tipo.text = "Ingrese valores válidos"
                return@setOnClickListener
            }

            // Validar valores positivos
            if (A <= 0 || B <= 0 || C <= 0) {
                tipo.text = "Los valores deben ser mayores a 0"
                return@setOnClickListener
            }

            // Validar si es triángulo
            if (A + B <= C || A + C <= B || B + C <= A) {
                tipo.text = "No es un triángulo válido"
                return@setOnClickListener
            }

            // Determinar tipo de triángulo
            tipo.text = when {
                A == B && B == C -> "Triángulo Equilátero"
                A == B || A == C || B == C -> "Triángulo Isósceles"
                else -> "Triángulo Escaleno"
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
