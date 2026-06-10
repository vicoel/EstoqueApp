package com.vicoel.estoquecomida.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ProdutoDao {

    @Insert
    suspend fun inserir(produto: Produto)

    @Update
    suspend fun atualizar(produto: Produto)

    @Delete
    suspend fun deletar(produto: Produto)

    @Query("SELECT * FROM Produto ORDER BY nome ASC")
    fun listar(): Flow<List<Produto>>

    @Query("SELECT * FROM Produto WHERE nome = :nome LIMIT 1")
    suspend fun buscarPorNome(nome: String): Produto?
}