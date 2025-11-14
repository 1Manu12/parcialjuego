package com.example.juegop

import android.os.Bundle
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class JuegoActivity : AppCompatActivity() {

    private val todasLasParejas = listOf(
        R.drawable.mirando,
        R.drawable.perro2,
        R.drawable.perro3,
        R.drawable.perro4,
        R.drawable.perro5,
        R.drawable.perro6,
        R.drawable.perro7,
        R.drawable.perro8,
        R.drawable.perro9,
        R.drawable.perro10
    )

    private var primeraCarta: ImageView? = null
    private var segundaCarta: ImageView? = null
    private var bloqueo = false
    private var movimientos = 0
    private lateinit var textoMovimientos: TextView
    private val cartasMap = mutableMapOf<ImageView, Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_juego)

        textoMovimientos = findViewById(R.id.textMovimientos)
        val textoNivel = findViewById<TextView>(R.id.textNivel)

        val nivel = intent.getStringExtra("nivel")

        textoNivel.text = when (nivel) {
            "facil" -> "Nivel Fácil"
            "medio" -> "Nivel Medio"
            "dificil" -> "Nivel Difícil"
            else -> ""
        }

        val numParejas = when (nivel) {
            "facil" -> 6
            "medio" -> 8
            "dificil" -> 10
            else -> 6
        }

        val cartasImg = todasLasParejas.shuffled().take(numParejas)
        val cartas = (cartasImg + cartasImg).shuffled()

        // =============================
        // CARGAR CARTAS EN LOS FRAMELAYOUTS
        // =============================
        for (i in 1..(numParejas * 2)) {

            val idFrame = resources.getIdentifier("card$i", "id", packageName)
            val frame = findViewById<FrameLayout>(idFrame)

            val cardView = layoutInflater.inflate(R.layout.card_item, frame, false)
            frame.addView(cardView)

            val front = cardView.findViewById<ImageView>(R.id.imagenCarta)
            val back = cardView.findViewById<ImageView>(R.id.cardBack)

            val imagen = cartas[i - 1]
            front.setImageResource(imagen)

            cartasMap[front] = imagen

            back.setOnClickListener {
                if (!bloqueo) voltearCarta(front, back)
            }
        }
    }

    private fun voltearCarta(front: ImageView, back: ImageView) {
        back.animate().alpha(0f).setDuration(200).withEndAction {
            back.visibility = ImageView.INVISIBLE
            front.visibility = ImageView.VISIBLE
            front.alpha = 0f
            front.animate().alpha(1f).setDuration(200)

            verificarSeleccion(front)
        }
    }

    private fun ocultarCarta(front: ImageView, back: ImageView) {
        front.animate().alpha(0f).setDuration(200).withEndAction {
            front.visibility = ImageView.INVISIBLE
            back.visibility = ImageView.VISIBLE
            back.alpha = 0f
            back.animate().alpha(1f).setDuration(200)
        }
    }

    private fun verificarSeleccion(carta: ImageView) {
        if (primeraCarta == null) {
            primeraCarta = carta
        } else {
            segundaCarta = carta
            movimientos++
            textoMovimientos.text = "Movimientos: $movimientos"
            bloqueo = true

            val img1 = cartasMap[primeraCarta]!!
            val img2 = cartasMap[segundaCarta]!!

            if (img1 == img2) {
                primeraCarta = null
                segundaCarta = null
                bloqueo = false
            } else {
                carta.postDelayed({
                    ocultarCarta(
                        primeraCarta!!,
                        (primeraCarta!!.parent as FrameLayout).findViewById(R.id.cardBack)
                    )
                    ocultarCarta(
                        segundaCarta!!,
                        (segundaCarta!!.parent as FrameLayout).findViewById(R.id.cardBack)
                    )

                    primeraCarta = null
                    segundaCarta = null
                    bloqueo = false
                }, 800)
            }
        }
    }
}