package com.example.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu)


        val btn_details = findViewById<Button>(R.id.btn_details)
        val btn_regresar = findViewById<Button>(R.id.btn_regresar)

        val tv_correo = findViewById<TextView>(R.id.tv_correo)

        val correoRecibido = intent.getStringExtra("CORREO_EXTRA")

        tv_correo.text = "Bienvenido, $correoRecibido"



        btn_regresar.setOnClickListener {


         finish()
        }


        btn_details.setOnClickListener {

            val intent = Intent(this, DetailActivity::class.java)

            startActivity(intent)

            finish()
        }


    }
}