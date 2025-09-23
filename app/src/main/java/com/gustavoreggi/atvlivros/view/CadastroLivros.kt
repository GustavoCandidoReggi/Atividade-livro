package com.gustavoreggi.atvlivros.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.gustavoreggi.atvlivros.datasource.DataSource
import com.gustavoreggi.atvlivros.datasource.autenticacao
import com.gustavoreggi.atvlivros.ui.theme.Purple40
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroLivro(navController: NavController) {
    var titulo by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf("") }
    var autorNameLivro by remember { mutableStateOf("") }
    var mensagem by remember { mutableStateOf("") }
    var scope = rememberCoroutineScope()

    val dataSource = DataSource()

    var Auth = autenticacao()

    var DrawerState = rememberDrawerState(initialValue = DrawerValue.Closed)



    ModalNavigationDrawer(
        drawerState = DrawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(text = "Perfil", modifier = Modifier.padding(20.dp),fontWeight = FontWeight.Bold)

                NavigationDrawerItem(
                    label = { Text(Auth.user?.email.toString()) },
                    selected = false,
                    onClick = { }
                )

                NavigationDrawerItem(
                    label = { Text( "Logout") },
                    selected = false,
                    icon = { Icon(Icons.Default.Close, contentDescription = "")} ,
                    onClick = {
                        Auth.logout()
                        navController.navigate("LoginPerfil")
                    }
                )

                HorizontalDivider()

                Text(text = "Menu do App de Livros", modifier = Modifier.padding(20.dp),fontWeight = FontWeight.Bold)



                NavigationDrawerItem(
                    label = {Text(text = "Lista de Livros")},
                    selected = false,
                    onClick = {navController.navigate("Listalivros")}
                )


                NavigationDrawerItem(
                    label = {Text(text = "Cadastro de Livros")},
                    selected = false,
                    onClick = {navController.navigate("CadastroLivros")}
                )


            }
        }
    ) {
        Scaffold(modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Gestão de Livros") },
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
                FloatingActionButton(onClick = { navController.navigate("ListaLivros") }) {
                    Icon(Icons.Default.Menu, contentDescription = "Adicionar")
                }
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                OutlinedTextField(
                    value = autorNameLivro,
                    onValueChange = { novoautorNameLivro ->
                        autorNameLivro = novoautorNameLivro
                    },
                    label = { Text(text = "Nome do Autor") }
                )
                Spacer(modifier = Modifier.size(4.dp))
                OutlinedTextField(
                    value = titulo,
                    onValueChange = { novoTitulo ->
                        titulo = novoTitulo
                    },
                    label = { Text(text = "Nome do livro") }
                )
                Spacer(modifier = Modifier.size(4.dp))
                OutlinedTextField(

                    value = genero,
                    onValueChange = { novoGenero ->
                        genero = novoGenero
                    },
                    label = { Text(text = "Genero de titulo") }
                )
                Spacer(modifier = Modifier.size(14.dp))
                Button(
                    onClick = {
                        if (autorNameLivro.isNotEmpty() && titulo.isNotEmpty() && genero.isNotEmpty()) {
                            dataSource.salvarLivro(autorNameLivro,
                                titulo,
                                genero,
                                onSucess = {
                                    mensagem = "✅ Sucesso ao Cadastrar !"
                                },
                                onFailure = { erro ->
                                    mensagem = "❌ Erro ao Cadastrar !"
                                }
                            )

                            genero = ""
                            titulo = ""
                            autorNameLivro = ""

                        }
                    },
                ) {
                    Text(text = "Cadastrar Tarefa")
                }
                Spacer(modifier = Modifier.size(20.dp))
                Text(text = mensagem)
            }
        }
    }
}