package com.vicoel.estoquecomida.ui.historico

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TelaHistorico(onVoltar: () -> Unit) {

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

            Text("Histórico")

            Text("Nenhuma movimentação ainda")
        }
    }
}