package com.vicoel.estoque.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.vicoel.estoque.ui.estoque.Produto

@Database(
    entities = [Produto::class, Movimentacao::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun produtoDao(): ProdutoDao

    abstract fun movimentacaoDao(): MovimentacaoDao
}