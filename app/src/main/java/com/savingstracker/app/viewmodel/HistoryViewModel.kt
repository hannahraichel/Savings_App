package com.savingstracker.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.savingstracker.app.data.database.SavingsDatabase
import com.savingstracker.app.data.entity.Transaction
import com.savingstracker.app.data.repository.SavingsRepository
import kotlinx.coroutines.launch

class HistoryViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: SavingsRepository
    
    val transactions: LiveData<List<Transaction>>
    
    init {
        val database = SavingsDatabase.getDatabase(application)
        repository = SavingsRepository(
            database.transactionDao(),
            database.categoryDao()
        )
        transactions = repository.getAllTransactions()
    }
    
    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            repository.deleteTransaction(transaction)
        }
    }
    
    suspend fun getTransactionById(id: Long): Transaction? {
        return repository.getTransactionById(id)
    }
}

