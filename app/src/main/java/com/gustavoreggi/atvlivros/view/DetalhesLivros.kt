package com.gustavoreggi.atvlivros.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.gustavoreggi.atvlivros.datasource.DataSource
import com.gustavoreggi.atvlivros.ui.theme.Purple40
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalheLivro(navController: NavController, nome:String?){
    val dataSource = DataSource()
    var listaLivros by remember { mutableStateOf <Map<String, Any>?>(null) }
    var mensagem by remember { mutableStateOf("") }
    var scope = rememberCoroutineScope()

    var DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    LaunchedEffect(Unit) {
        if (nome != null) {
            dataSource.detalhesLivros(
                nome = nome,
                onResult = {
                        nome -> listaLivros = nome
                },
                onFailure = {
                        e -> mensagem = "Erro: ${e.message}"
                }
            )
        }
    }
    ModalNavigationDrawer(
        drawerState = DrawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(text = "menu do App de Livros", modifier = Modifier.padding(16.dp))

                HorizontalDivider()


                NavigationDrawerItem(
                    label = { Text(text = "Lista de Livros") },
                    selected = false,
                    onClick = {navController.navigate("Listalivros")}
                )
                NavigationDrawerItem(
                    label = { Text(text = "Cadastro de Livros") },
                    selected = false,
                    onClick = {navController.navigate("CadastroLivros")}
                )
                NavigationDrawerItem(
                    label = { Text(text = "Detalhes Livros") },
                    selected = false,
                    onClick = {navController.navigate("DetalhesLivros")}
                )
            }
        }
    )
    {
        Scaffold(modifier = Modifier.fillMaxSize(),
            topBar = {

                TopAppBar(
                    title = { Text("Lista de detalhes dos livros") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple40,
                        titleContentColor = Color.White
                    ),
                    navigationIcon = {
                        IconButton(onClick = {
                            scope.launch {
                                DrawerState.apply {
                                    if (isClosed) open() else close()
                                }
                            }
                        }) {
                            Icon(
                                Icons.Default.Menu, contentDescription = "Icone de Menu",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                )
            },
            bottomBar = {
                BottomAppBar {
                }
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { navController.navigate("CadastroLivros") }) {
                    Icon(Icons.Default.Add, contentDescription = "Adicionar")
                }
            }
        ){
                innerPadding ->
            Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {

                LazyColumn(Modifier.fillMaxSize()) {
                     listaLivros?.let{ nome ->
                         item {
                             val n = nome["livro"] as? String ?: "Sem Nome"
                             val g = nome["genero"] as? String ?: "Sem Genero"
                             val a = nome["autorNameLivro"] as? String ?: "Sem nome do autor"
                             Row(modifier = Modifier.fillParentMaxWidth().padding(10.dp),
                                 horizontalArrangement = Arrangement.SpaceBetween) {

                                 Column {
                                     Text(text = "📌 $n", fontWeight = FontWeight.Bold)
                                     Text(text = "Autor: $a")
                                     Text(text = "Genero: $g")
                                 }



                             }
                             HorizontalDivider()
                         }
                    }

                }

                Text(text = mensagem, modifier = Modifier.padding(4.dp))
            }
        }
    }
}