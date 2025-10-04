package com.example.mylogin

import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.mylogin.databinding.ActivityMainBinding
import com.example.mylogin.databinding.ActivityMainRegistrarBinding
import android.database.sqlite.SQLiteDatabase

class MainActivityRegistrar : AppCompatActivity() {
    private lateinit var bindingRegis: ActivityMainRegistrarBinding
    private lateinit var dbServicios: DBHelperUsuario
    private lateinit var db: SQLiteDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bindingRegis = ActivityMainRegistrarBinding.inflate(layoutInflater)
        val view = bindingRegis.root
        setContentView(view)

        dbServicios = DBHelperUsuario(this) // El compilador infiere context =
        db = dbServicios.writableDatabase

        val intentPrinci = Intent(this, MainActivity::class.java)

        bindingRegis.btnRegistrar.setOnClickListener {
            // Tomamos los valores de las cajas de texto
            val user = bindingRegis.txtNewUsuario.text.toString()
            val pass = bindingRegis.txtNewPassword.text.toString()
            val corr = bindingRegis.txtCorreo.text.toString()
            val nom = bindingRegis.txtNombre.text.toString()

            // Creamos una variable para colocar llave -> valor
            val newReg = ContentValues()
            newReg.put("userLogin", user)
            newReg.put("userPass", pass)
            newReg.put("userEmail", corr)
            newReg.put("userNombre", nom)

            // Realizamos la inserción
            // ERROR CORREGIDO: Se eliminan los argumentos nombrados (table= y values=)
            val res = db.insert(
                "usuarios",
                null,
                newReg
            )
            db.close()

            if (res.toInt() == -1){
                // ERROR CORREGIDO: Se eliminan los argumentos nombrados (context= y text=)
                Toast.makeText(this, "No se pudo registrar el usuario", Toast.LENGTH_LONG).show()
            } else {
                bindingRegis.txtNewUsuario.text.clear()
                bindingRegis.txtNewPassword.text.clear()
                bindingRegis.txtCorreo.text.clear()
                bindingRegis.txtNombre.text.clear()

                // ERROR CORREGIDO: Se eliminan los argumentos nombrados (context= y text=)
                Toast.makeText(this, "Usuario regitrado con éxito", Toast.LENGTH_LONG).show()
                startActivity(intentPrinci)
            }
        }

        bindingRegis.btnCancelar.setOnClickListener {
            startActivity(intentPrinci)
        }
    }
}
