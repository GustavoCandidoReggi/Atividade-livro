package com.gustavoreggi.atvlivros.datasource

import android.util.Log
import androidx.compose.material3.Text
import com.google.firebase.Firebase
import com.google.firebase.auth.auth

class autenticacao {
    private val auth = Firebase.auth
    public val user = auth.currentUser

    public fun login(email: String, senha: String, onResult: (String) -> Unit) {
        auth.signInWithEmailAndPassword(email, senha)
            .addOnCompleteListener{ task ->
                if(task.isSuccessful){
                    Log.d("Autenticação", "Login efetuado com sucesso.")
                    onResult("ok")
                }else{
                    Log.d("Autenticação", "Erro durante login.")
                    onResult(task.exception.toString())
                    Log.d("Autenticação", task.exception?.message.toString())
                }
            }
    }

    public fun cadastro(email: String, senha: String, onResult: (String) -> Unit){
        auth.createUserWithEmailAndPassword(email, senha)
            .addOnCompleteListener{ task ->
                if(task.isSuccessful){
                    Log.d("Autenticação", "Conta criada com sucesso.")
                    onResult("ok")
                }else{
                    Log.d("Autenticação", "Erro durante criação da conta.")
                    onResult(task.exception.toString())
                    Log.d("Autenticação", task.exception?.message.toString())
                }
            }
    }

    public fun verificaLogado(): Boolean{
        if(auth.currentUser != null){
            return true
        }else{
            return false
        }
    }

    public fun logout(){
        auth.signOut()
    }

    public fun EmailMostra(email: String){
        println(email)

    }
}