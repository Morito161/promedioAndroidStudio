package com.example.promediodecuatrimestre

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class obtenerPromedio : AppCompatActivity() {

    private lateinit var calificacion1: EditText
    private lateinit var calificacion2: EditText
    private lateinit var calificacion3: EditText
    private lateinit var calificacion4: EditText
    private lateinit var calificacion5: EditText
    private lateinit var obtenerPromedio: Button
    private lateinit var limpiar: Button
    private lateinit var regresar: Button
    private lateinit var resultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_obtener_promedio)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        calificacion1 = findViewById(R.id.calificacion1)
        calificacion2 = findViewById(R.id.calificacion2)
        calificacion3 = findViewById(R.id.calificacion3)
        calificacion4 = findViewById(R.id.calificacion4)
        calificacion5 = findViewById(R.id.calificacion5)
        obtenerPromedio = findViewById(R.id.obtenerPromedio)
        limpiar = findViewById(R.id.limpiar)
        regresar = findViewById(R.id.regresar)
        resultado = findViewById(R.id.resultado)

        obtenerPromedio.setOnClickListener {
            val c1Str = calificacion1.text.toString()
            val c2Str = calificacion2.text.toString()
            val c3Str = calificacion3.text.toString()
            val c4Str = calificacion4.text.toString()
            val c5Str = calificacion5.text.toString()

            if (c1Str.isNotEmpty() && c2Str.isNotEmpty() && c3Str.isNotEmpty() && c4Str.isNotEmpty() && c5Str.isNotEmpty()) {
                try {
                    val c1 = c1Str.toDouble()
                    val c2 = c2Str.toDouble()
                    val c3 = c3Str.toDouble()
                    val c4 = c4Str.toDouble()
                    val c5 = c5Str.toDouble()

                    if (c1 in 0.0..10.0 && c2 in 0.0..10.0 && c3 in 0.0..10.0 && c4 in 0.0..10.0 && c5 in 0.0..10.0) {
                        val promedio = (c1 + c2 + c3 + c4 + c5) / 5
                        resultado.text = String.format("Tu Promedio es: %.1f", promedio)
                    } else {
                        Toast.makeText(this, "Las calificaciones deben estar entre 0.0 y 10.0", Toast.LENGTH_SHORT).show()
                    }
                } catch (e: NumberFormatException) {
                    Toast.makeText(this, "Por favor, ingrese números válidos", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Por favor, ingrese todas las calificaciones", Toast.LENGTH_SHORT).show()
            }
        }

        limpiar.setOnClickListener {
            calificacion1.text.clear()
            calificacion2.text.clear()
            calificacion3.text.clear()
            calificacion4.text.clear()
            calificacion5.text.clear()
            resultado.text = ""
        }

        regresar.setOnClickListener {
            finish()
        }
    }
}