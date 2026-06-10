package com.vicoel.estoquecomida.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.*
import com.vicoel.estoquecomida.ui.main.MainScreen
import com.vicoel.estoquecomida.ui.entrada.TelaEntrada
import com.vicoel.estoquecomida.ui.estoque.EstoqueViewModel
import com.vicoel.estoquecomida.ui.estoque.TelaEstoque
import com.vicoel.estoquecomida.ui.historico.TelaHistorico

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    // cria UMA única instância e mantém ela
    val viewModel = remember { EstoqueViewModel() }

    NavHost(
        navController = navController,
        startDestination = "menu"
    ) {

        composable("menu") {
            MainScreen(
                onEntradaClick = { navController.navigate("entrada") },
                onEstoqueClick = { navController.navigate("estoquecomida") },
                onHistoricoClick = { navController.navigate("historico") }
            )
        }

        composable("entrada") {
            TelaEntrada(
                onVoltar = { navController.popBackStack() },
                viewModel = viewModel
            )
        }

        composable("estoquecomida") {
            TelaEstoque(
                onVoltar = { navController.popBackStack() },
                viewModel = viewModel
            )
        }

        composable("historico") {
            TelaHistorico(
                onVoltar = { navController.popBackStack() }
            )
        }
    }
}