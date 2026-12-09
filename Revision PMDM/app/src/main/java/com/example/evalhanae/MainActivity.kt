package com.example.evalhanae

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.lifecycle.lifecycleScope
import com.example.evalhanae.db.AppDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Crear DB
        lifecycleScope.launch(Dispatchers.IO) {
            val db = AppDatabase(this@MainActivity)
            db.getEmpresaDao().obtenerTodos()
        }

        // 2. Recuperar vistas
        val usuario = findViewById<EditText>(R.id.edusuario)
        val contrasena = findViewById<EditText>(R.id.etcontrasena)
        val recordar = findViewById<CheckBox>(R.id.checkBoxRecordarme)
        val btnLogin = findViewById<Button>(R.id.btnIniciarSesion)
        val btnRegistro = findViewById<Button>(R.id.btnRegistrar)

        // 3. Remember Me
        val prefs = getSharedPreferences("contact_prefs", MODE_PRIVATE)

        usuario.setText(prefs.getString("usuario", ""))
        contrasena.setText(prefs.getString("password", ""))
        recordar.isChecked = prefs.getBoolean("recordar", false)

        // 4. Botón Login
        btnLogin.setOnClickListener {

            val usr = usuario.text.toString().trim()
            val pswd = contrasena.text.toString()

            prefs.edit {
                if (recordar.isChecked) {
                    putString("usuario", usr)
                    putString("password", pswd)
                    putBoolean("recordar", true)
                } else {
                    remove("usuario")
                    remove("password")
                    putBoolean("recordar", false)
                }
            }

            iniciarSesion(usr, pswd)
        }
    }

    // 5. Iniciar sesión
    private fun iniciarSesion(login: String, psd: String) {

        val dao = AppDatabase(this).getUsuarioDao()

        lifecycleScope.launch(Dispatchers.IO) {

            val resultado = dao.iniciarSesion(login, psd)

            withContext(Dispatchers.Main) {

                if (resultado != null) {


                    val intent = Intent(this@MainActivity, ContactosActivity::class.java)
                    intent.putExtra("idUsuario", resultado.id)
                    startActivity(intent)
                    finish()

                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Usuario o contraseña incorrectos",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}