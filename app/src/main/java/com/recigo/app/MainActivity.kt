package com.recigo.app

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etCorreo: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnIniciarSesion: Button
    private lateinit var tvOlvidePassword: TextView
    private lateinit var tvRegistrate: TextView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inicializarVistas()
        configurarListeners()
    }

    private fun inicializarVistas() {
        etCorreo         = findViewById(R.id.etCorreo)
        etPassword       = findViewById(R.id.etPassword)
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion)
        tvOlvidePassword = findViewById(R.id.tvOlvidePassword)
        tvRegistrate     = findViewById(R.id.tvRegistrate)
        progressBar      = findViewById(R.id.progressBar)
    }

    private fun configurarListeners() {
        btnIniciarSesion.setOnClickListener { intentarLogin() }

        tvRegistrate.setOnClickListener {
            startActivity(Intent(this, SeleccionTipoActivity::class.java))
        }

        tvOlvidePassword.setOnClickListener {
            Toast.makeText(this, "Recuperar contraseña", Toast.LENGTH_SHORT).show()
        }
    }

    private fun intentarLogin() {
        val correo   = etCorreo.text.toString().trim()
        val password = etPassword.text.toString().trim()

        if (!validarCampos(correo, password)) return

        mostrarCargando(true)

        android.os.Handler(mainLooper).postDelayed({
            mostrarCargando(false)
            if (correo == "test@recigo.com" && password == "123456") {
                Toast.makeText(this, "¡Bienvenido a ReciGo!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Correo o contraseña incorrectos", Toast.LENGTH_LONG).show()
            }
        }, 1500)
    }

    private fun validarCampos(correo: String, password: String): Boolean {
        if (TextUtils.isEmpty(correo)) {
            etCorreo.error = "Ingresa tu correo electrónico"
            etCorreo.requestFocus()
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.error = "Correo electrónico inválido"
            etCorreo.requestFocus()
            return false
        }
        if (TextUtils.isEmpty(password)) {
            etPassword.error = "Ingresa tu contraseña"
            etPassword.requestFocus()
            return false
        }
        if (password.length < 6) {
            etPassword.error = "Mínimo 6 caracteres"
            etPassword.requestFocus()
            return false
        }
        return true
    }

    private fun mostrarCargando(cargando: Boolean) {
        progressBar.visibility = if (cargando) View.VISIBLE else View.GONE
        btnIniciarSesion.isEnabled = !cargando
    }
}