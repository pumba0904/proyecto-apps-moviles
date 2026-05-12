package com.recigo.app

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SeleccionTipoActivity : AppCompatActivity() {

    private lateinit var cardCliente: LinearLayout
    private lateinit var cardReciclador: LinearLayout
    private lateinit var btnContinuar: Button

    private var tipoSeleccionado: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seleccion_tipo)

        inicializarVistas()
        configurarListeners()
    }

    private fun inicializarVistas() {
        cardCliente    = findViewById(R.id.cardCliente)
        cardReciclador = findViewById(R.id.cardReciclador)
        btnContinuar   = findViewById(R.id.btnContinuar)
    }

    private fun configurarListeners() {
        cardCliente.setOnClickListener {
            tipoSeleccionado = "cliente"
            cardCliente.setBackgroundResource(R.drawable.card_selector_selected)
            cardReciclador.setBackgroundResource(R.drawable.card_selector_normal)
            Toast.makeText(this, "Seleccionaste: Cliente", Toast.LENGTH_SHORT).show()
        }

        cardReciclador.setOnClickListener {
            tipoSeleccionado = "reciclador"
            cardReciclador.setBackgroundResource(R.drawable.card_selector_selected)
            cardCliente.setBackgroundResource(R.drawable.card_selector_normal)
            Toast.makeText(this, "Seleccionaste: Reciclador", Toast.LENGTH_SHORT).show()
        }

        btnContinuar.setOnClickListener {
            if (tipoSeleccionado.isEmpty()) {
                Toast.makeText(this, "Selecciona un tipo de cuenta", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            Toast.makeText(this, "Continuar como $tipoSeleccionado", Toast.LENGTH_SHORT).show()
        }
    }
}