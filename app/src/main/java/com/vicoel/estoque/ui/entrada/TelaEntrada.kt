package com.vicoel.estoquecomida.ui.entrada

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.vicoel.estoquecomida.ui.estoque.EstoqueViewModel

@Composable
fun TelaEntrada(onVoltar: () -> Unit, viewModel: EstoqueViewModel) {

    var nome by remember { mutableStateOf("") }
    var quantidade by remember { mutableStateOf("") }

    Scaffold { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Button(onClick = onVoltar) {
                Text("Voltar")
            }

            Text("Entrada de Produto")

            OutlinedTextField(
                value = nome,
                onValueChange = { nome = it },
                label = { Text("Nome do produto") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = quantidade,
                onValueChange = { quantidade = it },
                label = { Text("Quantidade") },
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    val qtd = quantidade.toIntOrNull() ?: 0

                    viewModel.adicionarProduto(nome, qtd)

                    nome = ""
                    quantidade = ""
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Adicionar")
            }
        }
    }
}