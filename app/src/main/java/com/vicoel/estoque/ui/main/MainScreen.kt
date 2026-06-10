package com.vicoel.estoquecomida.ui.main

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MainScreen(
    onEntradaClick: () -> Unit,
    onEstoqueClick: () -> Unit,
    onHistoricoClick: () -> Unit
) {
    Scaffold { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Button(
                onClick = onEntradaClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Entrada")
            }

            Button(
                onClick = onEstoqueClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Estoque")
            }

            Button(
                onClick = onHistoricoClick,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Histórico")
            }
        }
    }
}