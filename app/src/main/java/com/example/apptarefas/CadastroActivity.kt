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
            val tarefa = hashMapOf(
                "titulo" to tituloField.text.toString(),
                "descricao" to descricaoField.text.toString(),
                "data" to dataField.text.toString(),
                "prioridade" to prioridadeField.text.toString()
            )

            val userId = auth.currentUser?.uid
            if(userId != null){
                db.collection("usuarios").document(userId)
                    .collection("tarefas")
                    .add(tarefa)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Tarefa cadastrada!", Toast.LENGTH_SHORT).show()
                        // opcional: limpar campos
                        tituloField.text.clear()
                        descricaoField.text.clear()
                        dataField.text.clear()
                        prioridadeField.text.clear()
                    }
                    .addOnFailureListener {
                        Toast.makeText(this, "Erro ao salvar: ${it.message}", Toast.LENGTH_LONG).show()
                    }
            }
        }
    }
}
