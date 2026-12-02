package com.example.contactapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit

class MainActivity : AppCompatActivity() {
    //private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        //binding= ActivityMainBinding.inflate(layoutInflater)
        //setContentView(binding.root)


        val usuario = findViewById<EditText>(R.id.edusuario)
        val contrasena = findViewById<EditText>(R.id.etcontrasena)
        val recordar = findViewById<CheckBox>(R.id.checkBoxRecordarme)
        val btnLogin = findViewById<Button>(R.id.btnIniciarSesion)
        val btnRegistro = findViewById<Button>(R.id.btnRegistrar)
        val prefs=getSharedPreferences("contact_prefs",MODE_PRIVATE)

        val usuarioGuardado = prefs.getString("usuario", "")
        val passwordGuardado = prefs.getString("password", "")
        val recordarGuardado = prefs.getBoolean("recordar", false)

        usuario.setText(usuarioGuardado)
        contrasena.setText(passwordGuardado)
        recordar.isChecked = recordarGuardado


        btnLogin.setOnClickListener {

            val usr=usuario.text.toString().trim()
            val pswd=contrasena.text.toString().trim()

            if (usr.isEmpty()){
                usuario.error=getString(R.string.error_usuario)
            }else if(pswd.isEmpty()){
                contrasena.error=getString(R.string.error_password)
            }else if(pswd.length<8){
                contrasena.error=getString(R.string.error_longitud)
            }else if(!pswd.any { it.isDigit() }){
            contrasena.error = getString(R.string.error_numero)
            }else if(!pswd.any { !it.isLetterOrDigit() && !it.isWhitespace()}){
                contrasena.error = getString(R.string.error_especial)
            } else{
                Toast.makeText(this, getString(R.string.campos_correctos), Toast.LENGTH_SHORT).show()

                if (recordar.isChecked){
                    prefs.edit {
                        putString("usuario", usr).putString("password", pswd)
                            .putBoolean("recordar", true)
                    }
                }else{
                    prefs.edit {
                        remove("usuario")
                            .remove("password")
                            .putBoolean("recordar", false)
                    }
                }


            }
        }

        btnRegistro.setOnClickListener {
            val intent= Intent(this, RegistroActivity::class.java)
            startActivity(intent)
        }



    }
}