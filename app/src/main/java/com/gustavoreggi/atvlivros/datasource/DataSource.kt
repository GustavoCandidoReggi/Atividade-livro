package com.gustavoreggi.atvlivros.datasource

import com.google.firebase.firestore.FirebaseFirestore

class DataSource {
    private  val  db = FirebaseFirestore.getInstance()

    fun salvarLivro(autorNameLivro: String, livro: String, genero: String, onSucess: () -> Unit, onFailure: (Any?) -> Unit){

        val tarefaMap = hashMapOf(
            "livro" to livro,
            "genero" to genero,
            "autorNameLivro" to autorNameLivro
        )

        db.collection("Livros")
            .document(livro)
            .set(tarefaMap)
            .addOnSuccessListener {
                onSucess()
            }
            .addOnFailureListener {
                    erro -> onFailure( erro )
            }
    }
    fun listarLivros(onResult: (List<Map<String, Any>>) -> Unit, onFailure: (Exception) -> Unit) {
        db.collection("Livros")
            .get()
            .addOnSuccessListener { result ->
                val lista = result.mapNotNull { it.data }
                onResult(lista)
            }
            .addOnFailureListener { e ->
                onFailure(e)
            }
    }
    fun deletarLivro(livro: String){
        db.collection("Livros").document(livro).delete()
    }
    fun detalhesLivros(nome: String,onResult: (Map<String, Any>?) -> Unit, onFailure: (Exception) -> Unit) {
        db.collection("Livros").document(nome)
            .get()
            .addOnSuccessListener { result ->
                onResult(result.data)
            }
            .addOnFailureListener { e ->
                onFailure(e)
            }
    }

}