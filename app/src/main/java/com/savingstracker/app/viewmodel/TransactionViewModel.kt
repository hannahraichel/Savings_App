package com.savingstracker.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.savingstracker.app.data.database.SavingsDatabase
import com.savingstracker.app.data.entity.Category
import com.savingstracker.app.data.entity.Transaction
import com.savingstracker.app.data.repository.SavingsRepository
import kotlinx.coroutines.launch

class TransactionViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: SavingsRepository
    
    val categories = MutableLiveData<List<Category>>()
    val transactionSaved = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String>()
    
    init {
        val database = SavingsDatabase.getDatabase(application)
        repository = SavingsRepository(
            database.transactionDao(),
            database.categoryDao()
        )
        loadCategories()
    }
    
    private fun loadCategories() {
        repository.getAllCategories().observeForever { categoryList ->
            categories.postValue(categoryList)
        }
    }
    
    fun addTransaction(
        amount: Double,
        type: Transaction.TransactionType,
        target: Transaction.TransactionTarget,
        categoryId: Long?,
        note: String?
    ) {
        if (amount <= 0) {
            errorMessage.value = "Amount must be greater than 0"
            return
        }
        
        viewModelScope.launch {
            try {
                val transaction = Transaction(
                    amount = amount,
                    type = type,
                    target = target,
                    categoryId = categoryId,
                    note = note
                )
                repository.insertTransaction(transaction)
                transactionSaved.value = true
            } catch (e: Exception) {
                errorMessage.value = "Failed to save transaction: ${e.message}"
            }
        }
    }
    
    fun withdrawTransaction(
        amount: Double,
        target: Transaction.TransactionTarget,
        categoryId: Long?,
        note: String?,
        onBalanceExceeded: () -> Unit,
        onSuccess: () -> Unit
    ) {
        if (amount <= 0) {
            errorMessage.value = "Amount must be greater than 0"
            return
        }
        
        viewModelScope.launch {
            try {
                val currentBalance = repository.getBalanceForTarget(target, categoryId)
                
                if (amount > currentBalance) {
                    onBalanceExceeded()
                } else {
                    val transaction = Transaction(
                        amount = amount,
                        type = Transaction.TransactionType.WITHDRAW,
                        target = target,
                        categoryId = categoryId,
                        note = note
                    )
                    repository.insertTransaction(transaction)
                    transactionSaved.value = true
                    onSuccess()
                }
            } catch (e: Exception) {
                errorMessage.value = "Failed to save transaction: ${e.message}"
            }
        }
    }
    
    fun updateTransaction(transaction: Transaction) {
        viewModelScope.launch {
            try {
                repository.updateTransaction(transaction)
                transactionSaved.value = true
            } catch (e: Exception) {
                errorMessage.value = "Failed to update transaction: ${e.message}"
            }
        }
    }
    
    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            try {
                repository.deleteTransaction(transaction)
                transactionSaved.value = true
            } catch (e: Exception) {
                errorMessage.value = "Failed to delete transaction: ${e.message}"
            }
        }
    }
    
    suspend fun getTransactionById(id: Long): Transaction? {
        return repository.getTransactionById(id)
    }
}

