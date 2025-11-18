package com.example.apptarefas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class CadastroActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cadastro)

        val tituloField = findViewById<EditText>(R.id.tituloEditText)
        val descricaoField = findViewById<EditText>(R.id.descricaoEditText)
        val dataField = findViewById<EditText>(R.id.dataEditText)
        val prioridadeField = findViewById<EditText>(R.id.prioridadeEditText)
        val salvarButton = findViewById<Button>(R.id.salvarButton)

        salvarButton.setOnClickListener {

            val titulo = tituloField.text.toString().trim()
            val descricao = descricaoField.text.toString().trim()
            val data = dataField.text.toString().trim()
            val prioridade = prioridadeField.text.toString().trim()

            if (titulo.isEmpty() || descricao.isEmpty() || data.isEmpty() || prioridade.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val tarefa = hashMapOf(
                "titulo" to titulo,
                "descricao" to descricao,
                "data" to data,
                "prioridade" to prioridade.toInt()
            )

            val userId = auth.currentUser?.uid

            if (userId != null) {
                db.collection("usuarios").document(userId)
                    .collection("tarefas")
                    .add(tarefa)
                    .addOnSuccessListener {

                        Toast.makeText(this, "Tarefa cadastrada!", Toast.LENGTH_SHORT).show()

                        // Redirecionar para a Tela 3
                        startActivity(Intent(this, VisualizacaoActivity::class.java))
                        finish()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Erro ao salvar: ${it.message}", Toast.LENGTH_LONG).show()
                    }
            }
        }
    }
}
