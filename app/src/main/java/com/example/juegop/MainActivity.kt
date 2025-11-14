package com.example.juegop

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Quita la tuerca (ActionBar)
        supportActionBar?.hide()

        setContentView(R.layout.introduccion)

        val startGame = findViewById<LinearLayout>(R.id.startgame)
        val howToPlay = findViewById<LinearLayout>(R.id.howToPlayButton)

        startGame.setOnClickListener {
            mostrarSelectorDeNivel()
        }

        howToPlay.setOnClickListener {
            mostrarInstrucciones()
        }
    }

    // 🟠 Ventana emergente para elegir nivel
    private fun mostrarSelectorDeNivel() {
        val dialogView = layoutInflater.inflate(R.layout.ventanaemergente, null)

        val dialog = AlertDialog.Builder(this).create()
        dialog.setView(dialogView)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        val btnFacil = dialogView.findViewById<LinearLayout>(R.id.btnFacil)
        val btnMedio = dialogView.findViewById<LinearLayout>(R.id.btnMedio)
        val btnDificil = dialogView.findViewById<LinearLayout>(R.id.btnDificil)

        btnFacil.setOnClickListener {
            dialog.dismiss()
            iniciarJuego("facil")
        }

        btnMedio.setOnClickListener {
            dialog.dismiss()
            iniciarJuego("medio")
        }

        btnDificil.setOnClickListener {
            dialog.dismiss()
            iniciarJuego("dificil")
        }

        dialog.show()
    }

    // 🟡 Ventana emergente: Cómo jugar
    private fun mostrarInstrucciones() {
        val dialogView = layoutInflater.inflate(R.layout.ventana_como_jugar, null)

        val dialog = AlertDialog.Builder(this).create()
        dialog.setView(dialogView)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        dialog.show()
    }

    // 🟢 Iniciar actividad según el nivel
    private fun iniciarJuego(nivel: String) {
        val intent = Intent(this, JuegoActivity::class.java)
        intent.putExtra("nivel", nivel)
        startActivity(intent)
    }
}
