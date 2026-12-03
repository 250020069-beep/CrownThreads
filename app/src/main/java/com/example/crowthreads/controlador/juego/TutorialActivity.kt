package com.example.crowthreads.controlador.juego

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.crowthreads.R
import com.google.android.material.button.MaterialButton

class TutorialActivity : AppCompatActivity() {
    private var currentStep = 0
    private val stepIcons = arrayOf<String?>("👑", "👗", "💇‍♀️", "📸")
    private val stepColors = arrayOf<String?>("#FCEBF1", "#E8DFF5", "#FCE1E4", "#FFF0F5")
    private val stepTitles = arrayOf<String?>(
        "1. Bienvenida al Palacio",
        "2. Categorías de Vestuario",
        "3. Peinados y Accesorios",
        "4. Guarda tus Creaciones"
    )
    private val stepDescriptions = arrayOf<String?>(
        "En Crown & Threads tienes total libertad creativa. No hay niveles ni límites de tiempo: diseña atuendos a tu propio ritmo.",
        "Usa el menú lateral izquierdo del vestidor para elegir entre vestidos, zapatillas, sombreros y aretes.",
        "Toca las opciones de la barra inferior para probar distintos peinados y combinaciones sobre tu modelo al instante.",
        "Cuando termines tu diseño favorito, guárdalo en la Galería o ajusta tus preferencias en los Ajustes del Palacio."
    )

    private var tvStepIndicator: TextView? = null
    private var tvIcon: TextView? = null
    private var tvTitle: TextView? = null
    private var tvDescription: TextView? = null
    private var progressBar: ProgressBar? = null
    private var btnPrev: MaterialButton? = null
    private var btnNext: MaterialButton? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tutorial)

        tvStepIndicator = findViewById<TextView?>(R.id.tv_tutorial_step_indicator)
        tvIcon = findViewById<TextView?>(R.id.tv_tutorial_icon)
        tvTitle = findViewById<TextView?>(R.id.tv_tutorial_title)
        tvDescription = findViewById<TextView?>(R.id.tv_tutorial_description)
        progressBar = findViewById<ProgressBar?>(R.id.progress_tutorial)
        btnPrev = findViewById<MaterialButton?>(R.id.btn_prev_step)
        btnNext = findViewById<MaterialButton?>(R.id.btn_next_step)
        val btnSkip = findViewById<MaterialButton?>(R.id.btn_skip_tutorial)

        updateTutorialUI()

        if (btnSkip != null) {
            btnSkip.setOnClickListener(View.OnClickListener { v: View? -> finish() })
        }

        if (btnPrev != null) {
            btnPrev!!.setOnClickListener(View.OnClickListener { v: View? ->
                if (currentStep > 0) {
                    currentStep--
                    updateTutorialUI()
                }
            })
        }

        if (btnNext != null) {
            btnNext!!.setOnClickListener(View.OnClickListener { v: View? ->
                if (currentStep < stepTitles.size - 1) {
                    currentStep++
                    updateTutorialUI()
                } else {
                    finish()
                }
            })
        }
    }

    private fun updateTutorialUI() {
        val total = stepTitles.size
        if (tvStepIndicator != null) tvStepIndicator!!.setText("Paso " + (currentStep + 1) + " de " + total)
        if (progressBar != null) progressBar!!.setProgress(currentStep + 1)
        if (tvIcon != null) {
            tvIcon!!.setText(stepIcons[currentStep])
            tvIcon!!.setBackgroundColor(Color.parseColor(stepColors[currentStep]))
        }
        if (tvTitle != null) tvTitle!!.setText(stepTitles[currentStep])
        if (tvDescription != null) tvDescription!!.setText(stepDescriptions[currentStep])

        if (btnPrev != null) {
            btnPrev!!.setEnabled(currentStep > 0)
            btnPrev!!.setAlpha(if (currentStep > 0) 1.0f else 0.5f)
        }
        if (btnNext != null) {
            btnNext!!.setText(if (currentStep == total - 1) "¡COMENZAR!" else "SIGUIENTE")
        }
    }
}