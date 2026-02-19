package pe.peru.idat.app.app_galeria_fotos

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import pe.peru.idat.app.app_galeria_fotos.databinding.ActivityMainBinding
import java.io.File

class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var binding: ActivityMainBinding
    private var archivoFoto : File? = null
    private var rutaArchivoActual = ""


    companion object{
        private val FILE_PROVIDER_AUTHORITY = ""
        private val MIME_JPG = "image/jpeg"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        binding.btntomarfoto.setOnClickListener(this)
        binding.btncompartirfoto.setOnClickListener(this)
    }

    // Metodo al clickear
    override fun onClick(p0: View) {
        when(p0.id){
            R.id.btntomarfoto -> tomarfoto()
            R.id.btncompartirfoto -> compartirFoto()
        }
    }

    // Metodo tomar foto
    private fun tomarfoto(){

    }

    // Metodo compartir
    private fun compartirFoto(){

    }
}