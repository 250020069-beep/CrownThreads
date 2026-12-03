package com.example.crowthreads.controlador.juego

import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.crowthreads.R
import com.example.crowthreads.modelo.BD.CrownThreadsDBHelper
import com.example.crowthreads.modelo.entity.Atuendo
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class GaleriaActivity : AppCompatActivity() {

    private lateinit var dbHelper: CrownThreadsDBHelper
    private lateinit var contenedorLista: LinearLayout
    private lateinit var cardVacia: MaterialCardView
    private lateinit var tvContador: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.vista_galeria)

        dbHelper = CrownThreadsDBHelper(this)
        contenedorLista = findViewById(R.id.contenedor_lista_galeria)
        cardVacia = findViewById(R.id.card_galeria_vacia)
        tvContador = findViewById(R.id.tv_galeria_contador)

        findViewById<MaterialButton>(R.id.btn_volver_galeria)?.setOnClickListener {
            finish()
        }

        cargarAtuendosDesdeBD()
    }

    private fun cargarAtuendosDesdeBD() {
        contenedorLista.removeAllViews()
        val listaAtuendos = dbHelper.obtenerTodosLosAtuendos().filterNotNull()

        if (listaAtuendos.isEmpty()) {
            cardVacia.visibility = View.VISIBLE
            tvContador.text = "0 diseños guardados en el palacio"
            return
        }

        cardVacia.visibility = View.GONE
        val total = listaAtuendos.size
        tvContador.text = if (total == 1) "1 diseño guardado" else "$total diseños guardados"

        listaAtuendos.forEach { agregarTarjetaAtuendo(it) }
    }

    private fun agregarTarjetaAtuendo(atuendo: Atuendo) {
        val card = MaterialCardView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, 0, dpToPx(12)) }
            radius = dpToPx(18).toFloat()
            cardElevation = dpToPx(2).toFloat()
            setCardBackgroundColor(Color.parseColor("#FFFFFF"))
            strokeColor = Color.parseColor("#FAD2E1")
            strokeWidth = dpToPx(1)
        }

        val fila = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(dpToPx(14), dpToPx(14), dpToPx(14), dpToPx(14))
            gravity = Gravity.CENTER_VERTICAL
        }

        val icono = TextView(this).apply {
            layoutParams = LinearLayout.LayoutParams(dpToPx(46), dpToPx(46)).apply {
                setMargins(0, 0, dpToPx(12), 0)
            }
            text = "👑"
            textSize = 20f
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#FCEBF1"))
        }

        val infoColumna = LinearLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
            orientation = LinearLayout.VERTICAL
        }

        val tvTitulo = TextView(this).apply {
            text = "${atuendo.nombreDiseno} (${atuendo.personaje})"
            textSize = 15f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#5E3A47"))
        }

        val tvDetalle = TextView(this).apply {
            text = "👗 #${atuendo.vestidoId}  |  👠 #${atuendo.zapatillasId}  |  👒 #${atuendo.sombreroId}  |  ✨ #${atuendo.aretesId}  |  💇‍♀️ #${atuendo.peloId}"
            textSize = 11f
            setTextColor(Color.parseColor("#8C5C6F"))
            setPadding(0, dpToPx(4), 0, 0)
        }

        infoColumna.addView(tvTitulo)
        infoColumna.addView(tvDetalle)

        val btnEliminar = MaterialButton(this).apply {
            layoutParams = LinearLayout.LayoutParams(dpToPx(48), dpToPx(48))
            insetTop = 0
            insetBottom = 0
            setPadding(0, 0, 0, 0)
            text = "🗑️"
            textSize = 16f
            cornerRadius = dpToPx(24)
            backgroundTintList = ColorStateList.valueOf(Color.parseColor("#FCE1E4"))
            setOnClickListener {
                dbHelper.eliminarAtuendo(atuendo.id)
                Toast.makeText(this@GaleriaActivity, "Diseño eliminado", Toast.LENGTH_SHORT).show()
                cargarAtuendosDesdeBD()
            }
        }

        fila.addView(icono)
        fila.addView(infoColumna)
        fila.addView(btnEliminar)
        card.addView(fila)

        contenedorLista.addView(card)
    }

    private fun dpToPx(dp: Int): Int =
        Math.round(dp * resources.displayMetrics.density)
}