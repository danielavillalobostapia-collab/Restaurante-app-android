package com.example.myapplication

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import cl.restaurante.modelo.CuentaMesa
import cl.restaurante.modelo.ItemMenu
import cl.restaurante.modelo.ItemMesa
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {
    // Platillos disponibles según las instrucciones del taller
    private val pastelChoclo = ItemMenu("Pastel de Choclo", "12000")
    private val cazuela = ItemMenu("Cazuela", "10000")

    // Transformador de moneda para pesos chilenos (CLP)
    private val formatoPesos = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Conecta los elementos de la pantalla con el código

        val ingresarPastel = findViewById<EditText>(R.id.cantidadPastelChoclo)
        val ingresarCazuela = findViewById<EditText>(R.id.cantidadCazuela)
        val mostrarPrecioPastel = findViewById<TextView>(R.id.tvPrecioPastel)
        val mostrarPrecioCazuela = findViewById<TextView>(R.id.tvPrecioCazuela)
        val mostrarComida = findViewById<TextView>(R.id.tvSubtotal)
        val mostrarPropina = findViewById<TextView>(R.id.tvPropina)
        val mostrarTotal = findViewById<TextView>(R.id.tvTotal)
        val activarPropina = findViewById<Switch>(R.id.switchPropina)


        fun actualizarMontos() {
            // Leer los dos cuadritos (si están vacíos, usar 0)
            val cantPastel = ingresarPastel.text.toString().toIntOrNull() ?: 0
            val cantCazuela = ingresarCazuela.text.toString().toIntOrNull() ?: 0

            // Pasa los datos a las clases del modelo
            val itemPastel = ItemMesa(pastelChoclo, cantPastel)
            val itemCazuela = ItemMesa(cazuela, cantCazuela)
            val cuentaMesa = CuentaMesa(1)
            cuentaMesa.aceptaPropina = activarPropina.isChecked
            cuentaMesa.agregarItem(itemPastel)
            cuentaMesa.agregarItem(itemCazuela)

            // Guarda el total de cada plato (o solo su precio  si hay 0)
            var subtotalPastel = 0
            if (cantPastel > 0) {
                subtotalPastel = itemPastel.calcularSubtotal()
            } else {
                subtotalPastel = 12000
            }

            var subtotalCazuela = 0
            if (cantCazuela > 0) {
                subtotalCazuela = itemCazuela.calcularSubtotal()
            } else {
                subtotalCazuela = 10000
            }
            // Muestra los 5 valores con signo $ y punto
            mostrarPrecioPastel.text = formatoPesos.format(subtotalPastel)
            mostrarPrecioCazuela.text = formatoPesos.format(subtotalCazuela)
            mostrarComida.text = formatoPesos.format(cuentaMesa.calcularTotalSinPropina())
            mostrarPropina.text = formatoPesos.format(cuentaMesa.calcularPropina())
            mostrarTotal.text = formatoPesos.format(cuentaMesa.calcularTotalConPropina())
        }
        // Revisa cuando cambia el número escrito
        val escucharCantidad = object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                actualizarMontos()
            }
        }

        // Conecta ese aviso a las dos cajitas
        ingresarPastel.addTextChangedListener(escucharCantidad)
        ingresarCazuela.addTextChangedListener(escucharCantidad)

        // Recalcula cuando se prende o apaga la propina
        activarPropina.setOnCheckedChangeListener { _, _ ->
            actualizarMontos()
        }
        // Carga los montos al abrir la pantalla
        actualizarMontos()
    }
}
