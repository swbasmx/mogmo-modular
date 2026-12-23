package com.swbasmx.mogmomodular.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.swbasmx.mogmomodular.model.Movement
import kotlinx.coroutines.flow.Flow

@Dao
interface MovementDao {
    @Query("SELECT * FROM movements WHERE accountId = :accountId ORDER BY date DESC")
    fun getByAccount(accountId: Long): Flow<List<Movement>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(movement: Movement): Long

    @Query("SELECT COALESCE(SUM(amountCents), 0) FROM movements WHERE accountId = :accountId")
    fun sumByAccount(accountId: Long): Flow<Long>
}