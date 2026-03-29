package pe.edu.idat.app_retrofit_login.view

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import pe.edu.idat.app_retrofit_login.R
import pe.edu.idat.app_retrofit_login.databinding.ActivityHomeBinding
import pe.edu.idat.app_retrofit_login.db.PatitasRoomDatabase

class HomeActivity : AppCompatActivity(), View.OnClickListener {
    private lateinit var binding: ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        obtenerUsuarioLogueado()
        binding.btncerrarsesion.setOnClickListener(this)
    }

    private fun obtenerUsuarioLogueado() {
        val db = PatitasRoomDatabase.getDatabase(applicationContext)

        db.personaDao().obtener().observe(this, Observer { persona ->
            if (persona != null) {
                binding.tvNombreCompleto.text = "${persona.nombres} ${persona.apellidos}"
                binding.tvCorreo.text = persona.email
                binding.tvUsuario.text = persona.usuario
            }
        })
    }

    override fun onClick(v: View?) {
        cerrarSesion()
    }

    private fun cerrarSesion() {
        Thread {
            PatitasRoomDatabase.getDatabase(applicationContext)
                .personaDao()
                .eliminartodo()
            runOnUiThread {
                startActivity(
                    Intent(applicationContext, MainActivity::class.java)
                )
                finish()
            }
        }.start()
    }
}