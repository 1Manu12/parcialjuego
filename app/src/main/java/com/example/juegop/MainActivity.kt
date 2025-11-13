package com.example.juegop

import android.os.Bundle
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.introduccion)

        // Referencias a los botones
        val startGame = findViewById<LinearLayout>(R.id.startgame)
        val howToPlay = findViewById<LinearLayout>(R.id.howToPlayButton)

        // Cuando el usuario toque "START GAME"
        startGame.setOnClickListener {
            mostrarSelectorDeNivel()
        }

        // Cuando el usuario toque "How to play"
        howToPlay.setOnClickListener {
            mostrarInstrucciones()
        }
    }

    // 🟠 Ventana emergente para elegir el nivel
    private fun mostrarSelectorDeNivel() {
        val niveles = arrayOf("Fácil 🐶", "Medio 🐕", "Difícil 🐩")

        val builder = AlertDialog.Builder(this)
        builder.setTitle("Selecciona un nivel de dificultad:")
        builder.setItems(niveles) { dialog, which ->
            when (which) {
                0 -> iniciarJuego("facil")
                1 -> iniciarJuego("medio")
                2 -> iniciarJuego("dificil")
            }
        }
        builder.setNegativeButton("Cancelar", null)
        builder.show()
    }

    // Aquí podrías iniciar otra actividad o cargar el nivel
    private fun iniciarJuego(nivel: String) {
        val mensaje = when (nivel) {
            "facil" -> "Has elegido el nivel Fácil "
            "medio" -> "Has elegido el nivel Medio "
            "dificil" -> "Has elegido el nivel Difícil "
            else -> ""
        }

        val aviso = AlertDialog.Builder(this)
            .setTitle("Nivel seleccionado")
            .setMessage(mensaje)
            .setPositiveButton("¡Jugar!") { dialog, _ ->
                dialog.dismiss()
                // Aquí puedes abrir la actividad del juego real (memorama)
                // startActivity(Intent(this, memorama::class.java))
            }
            .show()
    }

    // 💛 Ventana emergente "Cómo jugar"
    private fun mostrarInstrucciones() {
        val mensaje = """
            Cómo jugar al Memo-Perros 🐾
            
            1.) Elige un nivel de dificultad.
            2️.) Da vuelta dos cartas por turno.
            3️.) Si las dos cartas tienen el mismo perrito, ¡ganas puntos!
            4️.) Si no coinciden, se voltean otra vez.
            5️.) Encuentra todas las parejas antes de que acabe el tiempo.
            
            ¡Diviértete y demuestra tu memoria perruna! 🐕💫
        """.trimIndent()

        val builder = AlertDialog.Builder(this)
        builder.setTitle("Cómo jugar 🐾")
        builder.setMessage(mensaje)
        builder.setPositiveButton("¡Entendido!") { dialog, _ ->
            dialog.dismiss()
        }
        builder.show()
    }
}
