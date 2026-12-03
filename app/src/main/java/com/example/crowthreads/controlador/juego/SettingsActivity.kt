package com.example.crowthreads.controlador.juego

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.HorizontalScrollView
import android.widget.SeekBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import com.example.crowthreads.R
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class SettingsActivity : AppCompatActivity() {
    private var selectedCharacterId = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val prefs = getSharedPreferences("CrownThreadsPrefs", MODE_PRIVATE)
        selectedCharacterId = prefs.getInt("SELECTED_CHARACTER", 1)

        val scrollCharacters =
            findViewById<HorizontalScrollView?>(R.id.horizontal_scroll_characters)
        val btnLeft = findViewById<MaterialButton?>(R.id.btn_scroll_left)
        val btnRight = findViewById<MaterialButton?>(R.id.btn_scroll_right)

        if (btnLeft != null && scrollCharacters != null) {
            btnLeft.setOnClickListener(View.OnClickListener { v: View? ->
                scrollCharacters.smoothScrollBy(
                    -280,
                    0
                )
            })
        }
        if (btnRight != null && scrollCharacters != null) {
            btnRight.setOnClickListener(View.OnClickListener { v: View? ->
                scrollCharacters.smoothScrollBy(
                    280,
                    0
                )
            })
        }

        val card1 = findViewById<MaterialCardView?>(R.id.card_character_1)
        val card2 = findViewById<MaterialCardView?>(R.id.card_character_2)
        val card3 = findViewById<MaterialCardView?>(R.id.card_character_3)
        val card4 = findViewById<MaterialCardView?>(R.id.card_character_4)
        val cards = arrayOf<MaterialCardView?>(card1, card2, card3, card4)

        if (selectedCharacterId >= 1 && selectedCharacterId <= cards.size) {
            highlightCard(cards[selectedCharacterId - 1], cards)
        }

        for (i in cards.indices) {
            val id = i + 1
            if (cards[i] != null) {
                cards[i]!!.setOnClickListener(View.OnClickListener { v: View? ->
                    selectedCharacterId = id
                    highlightCard(cards[id - 1], cards)
                    Toast.makeText(this, "Modelo " + id + " seleccionada", Toast.LENGTH_SHORT)
                        .show()
                })
            }
        }

        val switchSave = findViewById<SwitchCompat?>(R.id.switch_save_outfit)
        val switchSparkle = findViewById<SwitchCompat?>(R.id.switch_sparkle_effects)
        val seekMusic = findViewById<SeekBar?>(R.id.seekbar_music)
        val btnSave = findViewById<MaterialButton?>(R.id.btn_save_settings)

        if (switchSave != null) switchSave.setChecked(prefs.getBoolean("SAVE_OUTFIT", true))
        if (switchSparkle != null) switchSparkle.setChecked(
            prefs.getBoolean(
                "SPARKLE_EFFECTS",
                true
            )
        )
        if (seekMusic != null) seekMusic.setProgress(prefs.getInt("MUSIC_VOLUME", 75))

        if (btnSave != null) {
            btnSave.setOnClickListener(View.OnClickListener { v: View? ->
                val editor = prefs.edit()
                editor.putInt("SELECTED_CHARACTER", selectedCharacterId)
                if (switchSave != null) editor.putBoolean("SAVE_OUTFIT", switchSave.isChecked())
                if (switchSparkle != null) editor.putBoolean(
                    "SPARKLE_EFFECTS",
                    switchSparkle.isChecked()
                )
                if (seekMusic != null) editor.putInt("MUSIC_VOLUME", seekMusic.getProgress())
                editor.apply()

                Toast.makeText(this, "¡Ajustes guardados! 🌸", Toast.LENGTH_SHORT).show()
                finish()
            })
        }
    }

    private fun highlightCard(selected: MaterialCardView?, allCards: Array<MaterialCardView?>) {
        for (card in allCards) {
            if (card != null) {
                card.setCardBackgroundColor(
                    if (card === selected) Color.parseColor("#FAD2E1") else Color.parseColor("#FFFFFF")
                )
            }
        }
    }
}