package com.vicoel.estoquecomida.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MovimentacaoDao {

    @Insert
    suspend fun inserir(movimentacao: Movimentacao)

    @Query("SELECT * FROM Movimentacao ORDER BY timestamp DESC")
    fun listar(): Flow<List<Movimentacao>>
}