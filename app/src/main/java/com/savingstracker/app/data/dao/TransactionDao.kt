package com.savingstracker.app.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.savingstracker.app.data.entity.Transaction

@Dao
interface TransactionDao {
    
    @Query("SELECT * FROM transactions ORDER BY dateTime DESC")
    fun getAllTransactions(): LiveData<List<Transaction>>
    
    @Query("SELECT * FROM transactions WHERE categoryId = :categoryId ORDER BY dateTime DESC")
    fun getTransactionsByCategory(categoryId: Long): LiveData<List<Transaction>>
    
    @Query("SELECT * FROM transactions WHERE target = 'MAIN_SAVINGS' ORDER BY dateTime DESC")
    suspend fun getMainSavingsTransactions(): List<Transaction>
    
    @Query("SELECT * FROM transactions WHERE id = :id")
    suspend fun getTransactionById(id: Long): Transaction?
    
    @Insert
    suspend fun insertTransaction(transaction: Transaction): Long
    
    @Update
    suspend fun updateTransaction(transaction: Transaction)
    
    @Delete
    suspend fun deleteTransaction(transaction: Transaction)
    
    @Query("DELETE FROM transactions WHERE id = :id")
    suspend fun deleteTransactionById(id: Long)
    
    @Query("SELECT SUM(CASE WHEN type = 'ADD' THEN amount ELSE -amount END) FROM transactions WHERE target = 'MAIN_SAVINGS'")
    suspend fun getMainSavingsBalance(): Double?
    
    @Query("SELECT SUM(CASE WHEN type = 'ADD' THEN amount ELSE -amount END) FROM transactions WHERE categoryId = :categoryId")
    suspend fun getCategoryBalance(categoryId: Long): Double?
    
    @Query("SELECT SUM(CASE WHEN type = 'ADD' THEN amount ELSE -amount END) FROM transactions")
    suspend fun getTotalBalance(): Double?
}

