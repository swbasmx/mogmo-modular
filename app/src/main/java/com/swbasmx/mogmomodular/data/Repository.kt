package com.swbasmx.mogmomodular.data

import com.swbasmx.mogmomodular.model.Account
import com.swbasmx.mogmomodular.model.Movement
import kotlinx.coroutines.flow.Flow

class Repository(
    private val accountDao: AccountDao,
    private val movementDao: MovementDao
) {
    fun accounts(): Flow<List<Account>> = accountDao.getAll()
    fun account(id: Long): Flow<Account?> = accountDao.getByIdFlow(id)
    suspend fun getAccount(id: Long): Account? = accountDao.getById(id)
    suspend fun addAccount(account: Account): Long = accountDao.insert(account)
    suspend fun deleteAccount(account: Account) = accountDao.delete(account)

    fun movements(accountId: Long): Flow<List<Movement>> = movementDao.getByAccount(accountId)
    fun movementSum(accountId: Long): Flow<Long> = movementDao.sumByAccount(accountId)
    suspend fun addMovement(movement: Movement): Long = movementDao.insert(movement)
}