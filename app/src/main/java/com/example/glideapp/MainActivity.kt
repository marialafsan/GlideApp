package com.example.glideapp

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.ImageView
import android.widget.Switch
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {

    private lateinit var imgFoto: ImageView
    private lateinit var btnGlide: Button
    private lateinit var swCircle: Switch

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        inicializarComponentes()
        configurarEventos()

    }

    private fun inicializarComponentes(){

        imgFoto = findViewById(R.id.img_foto)
        btnGlide = findViewById(R.id.btn_glide)
        swCircle = findViewById(R.id.switch1)

    }

    private fun configurarEventos() {

        btnGlide.setOnClickListener {
            val url = "https://picsum.photos/300?random=${System.currentTimeMillis()}"
            if (swCircle.isChecked) {
                cargarCircle(url)
            } else {
                cargarNormal(url)
            }
        }
    }

    private fun cargarNormal(url: String) {
        Glide.with(this)
            .load(url)
            .placeholder(android.graphics.drawable.ColorDrawable(android.graphics.Color.WHITE))
            .error(android.graphics.drawable.ColorDrawable(android.graphics.Color.RED))
            .centerCrop()
            .into(imgFoto)
    }

    private fun cargarCircle(url: String) {
        Glide.with(this)
            .load(url)
            .placeholder(android.graphics.drawable.ColorDrawable(android.graphics.Color.WHITE))
            .error(android.graphics.drawable.ColorDrawable(android.graphics.Color.RED))
            .circleCrop()
            .into(imgFoto)
    }


}