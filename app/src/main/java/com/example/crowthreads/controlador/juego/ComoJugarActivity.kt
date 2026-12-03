package com.example.crowthreads.controlador.juego

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.crowthreads.R
import com.google.android.material.button.MaterialButton

class ComoJugarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.viata_como_se_juega)

        val btnVolver = findViewById<MaterialButton?>(R.id.btn_volver_como_jugar)
        if (btnVolver != null) {
            btnVolver.setOnClickListener(View.OnClickListener { v: View? -> finish() })
        }
    }
}