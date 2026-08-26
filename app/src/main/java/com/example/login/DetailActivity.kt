package com.example.login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail)

        val btn_regresar = findViewById<Button>(R.id.btn_regresar)

        btn_regresar.setOnClickListener {
            val intent = Intent(this, MenuActivity::class.java)


            startActivity(intent)

            finish()
        }

    }
}