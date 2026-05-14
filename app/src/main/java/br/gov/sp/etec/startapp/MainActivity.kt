package br.gov.sp.etec.startapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val intentLogin = Intent(this, HomeAcitivy2::class.java)
        val btnLogin = findViewById<Button>(R.id.buttonLogin)
        val editTextEmailLogin = findViewById<EditText>(R.id.editTextEmail)
        val editTextSenhaLogin = findViewById<EditText>(R.id.editTextSenha)
        btnLogin.setOnClickListener {
            if(editTextEmailLogin.text.isEmpty() || editTextSenhaLogin.text.isEmpty()){
                Toast.makeText(this@MainActivity,"Ops! Parece que tem algo errado!", Toast.LENGTH_LONG).show()

            }else {
                if (editTextEmailLogin.text.toString().equals("teste@teste.com") && editTextSenhaLogin.text.toString().equals("1234")) {
                    startActivity(intentLogin)
            }else{
                    Toast.makeText(this@MainActivity,"Usuário Inválido ", Toast.LENGTH_LONG).show()

                }
        }
}
        val intentCadastropag = Intent(this, Cadastropag::class.java)
        val btnCadastropag = findViewById<Button>(R.id.buttonCadastrar)
        btnCadastropag.setOnClickListener {
            startActivity(intentCadastropag)
        }
    }
}