package com.example.counterpm

import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.counterpm.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {


    private lateinit var binding : ActivityMainBinding

    private var contador :Int =0

    private lateinit var counterFragment: FramentCounter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔹 Inicializamos ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 🔹 Recuperamos el contador si la Activity se recrea
          if(savedInstanceState != null){

              contador= savedInstanceState.getInt("contador")
          }

        // 🔹 Creamos el Fragment

        counterFragment = FramentCounter()

        // 🔹 Agregamos el Fragment al layout usando commitNow() para que sea sincrónico
          supportFragmentManager.beginTransaction()
              .replace(R.id.fragmentContainer, counterFragment)
              .commitNow()


        // 🔹 Inicializamos los TextViews después de agregar el Fragment
        binding.textViewCounter.text = contador.toString()
        // le paso los parametros al segundon fragmento
        counterFragment.actualizarContador(contador)

        binding.buttonIncrement.setOnClickListener {
            contador++
            actualizarUI()
        }

        // 🔹 Botón Decrementar

        binding.buttonDecrement.setOnClickListener {
            contador --
            actualizarUI()
        }




    }

    private fun actualizarUI(){

        binding.textViewCounter.text= contador.toString()
        counterFragment.actualizarContador(contador)

    }


    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("contador", contador)
    }



}