package com.gustavoreggi.atvlivros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gustavoreggi.atvlivros.ui.theme.AtvLivrosTheme
import com.gustavoreggi.atvlivros.view.Cadastro
import com.gustavoreggi.atvlivros.view.CadastroLivro
import com.gustavoreggi.atvlivros.view.DetalheLivro
import com.gustavoreggi.atvlivros.view.ListaLivro
import com.gustavoreggi.atvlivros.view.Login

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AtvLivrosTheme {
                val navControuller = rememberNavController()
                NavHost(navControuller, startDestination = "LoginPerfil") {
                    composable(route = "LoginPerfil") {
                        Login(navControuller)
                    }
                    composable(route = "CadastroLogin") {
                        Cadastro(navControuller)
                    }
                    composable(route = "CadastroLivros") {
                        CadastroLivro(navControuller)
                    }
                    composable(route = "ListaLivros"){
                        ListaLivro(navControuller)
                    }
                    composable(route = "DetalhesLivros/{nome}"){ valor ->
                        val nome = valor.arguments?.getString("nome")
                        DetalheLivro(navControuller, nome)
                    }
                }
            }
        }
    }
}