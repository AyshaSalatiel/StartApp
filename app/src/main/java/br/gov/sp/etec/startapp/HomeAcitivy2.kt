package br.gov.sp.etec.startapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class HomeAcitivy2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_painel)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val intentVagasOcupadas = Intent(this, VagasOcupadasActivity::class.java)
        val btnVagasOcupadas = findViewById<Button>(R.id.btnVagasOcupadas)
        btnVagasOcupadas.setOnClickListener {
            startActivity(intentVagasOcupadas)
        }

        val intentVagasLivres = Intent(this, VagasLivresActivity::class.java)
        val btnVagasLivres = findViewById<Button>(R.id.btnVagasLivres)
        btnVagasLivres.setOnClickListener {
            startActivity(intentVagasLivres)
        }

        val intentEntrada = Intent(this, EntradaActivity::class.java)
        val btnEntrada = findViewById<Button>(R.id.btnEntrada)
        btnEntrada.setOnClickListener {
            startActivity(intentEntrada)
        }

        val intentSaida = Intent(this, SaidaActivity::class.java)
        val btnSaida = findViewById<Button>(R.id.btnSaida)
        btnSaida.setOnClickListener {
            startActivity(intentEntrada)
        }

        val intentHistorico = Intent(this, HistoricoActivity::class.java)
        val btnHistorico = findViewById<Button>(R.id.btnHistorico)
        btnHistorico.setOnClickListener {
            startActivity(intentHistorico)
        }

    }
}