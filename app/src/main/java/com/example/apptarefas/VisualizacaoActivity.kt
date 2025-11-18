package com.example.apptarefas

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class VisualizacaoActivity : AppCompatActivity() {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_visualizacao) // XML que você corrigiu

        val container = findViewById<LinearLayout>(R.id.containerTarefas)

        val userId = auth.currentUser?.uid
        if (userId != null) {
            db.collection("usuarios").document(userId)
                .collection("tarefas")
                .get()
                .addOnSuccessListener { documents ->
                    if (documents.isEmpty) {
                        val tv = TextView(this)
                        tv.text = "Nenhuma tarefa cadastrada."
                        tv.textSize = 18f
                        container.addView(tv)
                    } else {
                        for (doc in documents) {
                            val titulo = doc.getString("titulo") ?: ""
                            val descricao = doc.getString("descricao") ?: ""
                            val data = doc.getString("data") ?: ""
                            val prioridade = doc.getString("prioridade") ?: ""

                            val tv = TextView(this)
                            tv.text = """
                                --- Tarefa ---
                                Título: $titulo
                                Descrição: $descricao
                                Data: $data
                                Prioridade: $prioridade
                                ----------------
                            """.trimIndent()
                            tv.textSize = 18f
                            tv.setPadding(20, 20, 20, 20)

                            container.addView(tv)
                        }
                    }
                }
                .addOnFailureListener {
                    Toast.makeText(
                        this,
                        "Erro ao carregar tarefas: ${it.message}",
                        Toast.LENGTH_LONG
                    ).show()
                }
        } else {
            Toast.makeText(this, "Usuário não logado", Toast.LENGTH_LONG).show()
        }
    }
}
