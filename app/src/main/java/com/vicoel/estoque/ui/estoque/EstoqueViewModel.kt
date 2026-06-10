package com.vicoel.estoque.ui.estoque

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.room.Entity

@Entity
data class Produto(
    val nome: String,
    val quantidade: Int
)

class EstoqueViewModel : ViewModel() {

    // lista observável pelo Compose
    private val _produtos = mutableStateListOf<Produto>()
    val produtos: List<Produto> = _produtos

    fun adicionarProduto(nome: String, quantidade: Int) {
        if (nome.isBlank() || quantidade <= 0) return

        // se já existe, soma a quantidade
        val index = _produtos.indexOfFirst { it.nome.equals(nome, ignoreCase = true) }

        if (index >= 0) {
            val atual = _produtos[index]
            _produtos[index] = atual.copy(
                quantidade = atual.quantidade + quantidade
            )
        } else {
            _produtos.add(Produto(nome, quantidade))
        }
    }
}