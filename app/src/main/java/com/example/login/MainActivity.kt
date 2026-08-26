package com.example.login

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        // ==========================================
        // 1. REFERENCIAR COMPONENTES DESDE EL LAYOUT
        // ==========================================
        val et_correo = findViewById<EditText>(R.id.et_correo)
        val et_contrasenia = findViewById<EditText>(R.id.et_contrasenia)
        val btn_ingresar = findViewById<Button>(R.id.btn_details)

        btn_ingresar.setOnClickListener {

            val correo = et_correo.text.toString().trim()
            val contrasenia = et_contrasenia.text.toString()

            if (correo.isEmpty()) {
                Toast.makeText(
                    this,
                    "Por favor ingresa tu correo electrónico",
                    Toast.LENGTH_SHORT
                ).show()
            }
            else if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
                Toast.makeText(
                    this,
                    "Por favor ingresa un correo electrónico válido",
                    Toast.LENGTH_SHORT
                ).show()
            }
            else if (contrasenia.isEmpty()) {
                Toast.makeText(
                    this,
                    "Por favor ingresa tu contraseña",
                    Toast.LENGTH_SHORT
                ).show()
            }

            else if (contrasenia.length < 6) {

                Toast.makeText(
                    this,
                    "La contraseña debe tener mínimo 6 caracteres",
                    Toast.LENGTH_SHORT
                ).show()
            }
            else {
                val intent = Intent(this, MenuActivity::class.java)

                intent.putExtra("CORREO_EXTRA", correo)



                startActivity(intent)
            }

        }


    }
}