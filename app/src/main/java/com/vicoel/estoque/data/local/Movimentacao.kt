package com.vicoel.estoquecomida.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Movimentacao(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val nomeProduto: String,
    val quantidade: Int,
    val tipo: String, // "ENTRADA" ou "SAIDA"
    val timestamp: Long = System.currentTimeMillis()
)