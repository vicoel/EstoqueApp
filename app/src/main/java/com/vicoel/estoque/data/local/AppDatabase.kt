package com.vicoel.estoquecomida.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Produto::class, Movimentacao::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun produtoDao(): ProdutoDao

    abstract fun movimentacaoDao(): MovimentacaoDao
}