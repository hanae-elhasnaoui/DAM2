package com.example.contactapp

import android.annotation.SuppressLint
import android.app.DatePickerDialog
import android.content.DialogInterface
import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.DatePicker
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RegistroActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_registro)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.registro)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val usuario=findViewById<EditText>(R.id.etUsuario).text.toString().trim()
        val img=findViewById<ImageView>(R.id.imgFoto)
        val nombre=findViewById<EditText>(R.id.etNombre).text.toString().trim()
        val apellido=findViewById<EditText>(R.id.etApellidos).text.toString().trim()
        val email=findViewById<EditText>(R.id.etEmail).text.toString().trim()
        val fecha =findViewById<EditText>(R.id.etFecha)
        val psd=findViewById<EditText>(R.id.etcontrasena).text.toString().trim()
        val psdconf=findViewById<EditText>(R.id.etConfirmarPassword).text.toString().trim()

        val guardar=findViewById<Button>(R.id.btnGuardar)
        val volver = findViewById<Button>(R.id.btnVolver)

        img.setOnClickListener {
            val opciones=arrayOf("camera","Galeria")
            val dialog= AlertDialog.Builder(this)
            dialog.setTitle(getString(R.string.titledia))

            val calback= object : DialogInterface.OnClickListener{
                override fun onClick(dialog: DialogInterface?, which: Int) {
                    TODO("Not yet implemented")
                }

            }
            //val intent= Intent()
        }
        volver.setOnClickListener {
            finish()
        }

        fecha.setOnClickListener {
            val callback =object : DatePickerDialog.OnDateSetListener{
                override fun onDateSet(
                    view: DatePicker?,
                    year: Int,
                    month: Int,
                    dayOfMonth: Int
                ) {
                    fecha.setText(dayOfMonth.toString()+"/"+(month+1)+"/"+year)
                }

            }

            val datePick= DatePickerDialog(this,callback,2000,0,1)
            datePick.datePicker.maxDate= System.currentTimeMillis()
            datePick.show()
        }

        guardar.setOnClickListener {


        }

    }
}