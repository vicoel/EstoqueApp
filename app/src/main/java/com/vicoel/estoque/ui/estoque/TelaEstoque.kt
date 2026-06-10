package com.vicoel.estoquecomida.ui.estoque

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TelaEstoque(
    onVoltar: () -> Unit,
    viewModel: EstoqueViewModel
) {

    val lista = viewModel.produtos

    Scaffold { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {

            Button(onClick = onVoltar) {
                Text("Voltar")
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Estoque")

            Spacer(modifier = Modifier.height(8.dp))

            LazyColumn {
                items(lista) { produto ->
                    Text("${produto.nome} - ${produto.quantidade}")
                }
            }
        }
    }
}