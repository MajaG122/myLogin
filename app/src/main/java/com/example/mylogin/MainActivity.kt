package com.example.mylogin

import android.content.Intent
import android.database.sqlite.SQLiteDatabase
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.mylogin.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var dbHelper: DBHelperUsuario

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view = binding.root
        setContentView(view)

        dbHelper = DBHelperUsuario(this)

        binding.btnLogin.setOnClickListener {

            val loginInput = binding.txtUsuario.text.toString()
            val passInput = binding.txtPassword.text.toString()
            val db = dbHelper.readableDatabase
            val selectionArgs = arrayOf(loginInput, passInput)
            val cursor = db.rawQuery(
                "SELECT * FROM usuarios WHERE userLogin = ? AND userPass = ?",
                selectionArgs
            )

            if (cursor.moveToFirst()) {
                Toast.makeText(this, "El usuario es correcto :-)", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Usuario inválido :-(", Toast.LENGTH_SHORT).show()
            }

            cursor.close()
            db.close()
        }

        binding.tvRegistrarse.setOnClickListener {
            val intentRegistrar = Intent(this, MainActivityRegistrar::class.java)
            startActivity(intentRegistrar)
        }
    }
}
