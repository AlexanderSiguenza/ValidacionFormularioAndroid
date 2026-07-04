package edu.udb.validacionformulario
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    // Declaración de los elementos de la interfaz
    private lateinit var etNombre: EditText
    private lateinit var etCorreo: EditText
    private lateinit var etDui: EditText
    private lateinit var btnValidar: Button
    private lateinit var tvResultado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Enlazar las variables con los componentes del layout
        etNombre = findViewById(R.id.etNombre)
        etCorreo = findViewById(R.id.etCorreo)
        etDui = findViewById(R.id.etDui)
        btnValidar = findViewById(R.id.btnValidar)
        tvResultado = findViewById(R.id.tvResultado)

        // Listener del botón
        btnValidar.setOnClickListener {
            validarFormulario()
        }
    }

    // Método que valida todos los campos del formulario
    private fun validarFormulario() {
        // Obtener el texto de cada campo y quitar espacios sobrantes
        val nombre = etNombre.text.toString().trim()
        val correo = etCorreo.text.toString().trim()
        val dui = etDui.text.toString().trim()

        // Expresión regular para el formato del DUI: 8 dígitos, guion y 1 dígito
        val patronDui = Regex("^\\d{8}-\\d\$")

        // 1. Validar Nombre (no vacío)
        if (nombre.isEmpty()) {
            mostrarError(getString(R.string.error_nombre))
            return
        }

        // 2. Validar Correo (no vacío y con formato correcto)
        if (correo.isEmpty()) {
            mostrarError(getString(R.string.error_correo_vacio))
            return
        }
        // Patterns.EMAIL_ADDRESS es un patrón oficial de Android para validar correos
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            mostrarError(getString(R.string.error_correo_formato))
            return
        }

        // 3. Validar DUI (no vacío y con formato ########-#)
        if (dui.isEmpty()) {
            mostrarError(getString(R.string.error_dui_vacio))
            return
        }
        if (!patronDui.matches(dui)) {
            mostrarError(getString(R.string.error_dui_formato))
            return
        }

        // Si pasó todas las validaciones: mostrar éxito en color verde
        tvResultado.text = getString(R.string.exito)
        tvResultado.setTextColor(ContextCompat.getColor(this, R.color.exito))
    }

    // Método auxiliar para mostrar un error con Toast y pintar el resultado en rojo
    private fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
        tvResultado.text = mensaje
        tvResultado.setTextColor(ContextCompat.getColor(this, R.color.error))
    }
}