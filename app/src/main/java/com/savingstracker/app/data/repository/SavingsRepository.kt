package com.savingstracker.app.data.repository

import androidx.lifecycle.LiveData
import com.savingstracker.app.data.dao.CategoryDao
import com.savingstracker.app.data.dao.TransactionDao
import com.savingstracker.app.data.entity.Category
import com.savingstracker.app.data.entity.Transaction
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class SavingsRepository(
    private val transactionDao: TransactionDao,
    private val categoryDao: CategoryDao
) {
    
    // Transaction operations
    fun getAllTransactions(): LiveData<List<Transaction>> = transactionDao.getAllTransactions()
    
    fun getTransactionsByCategory(categoryId: Long): LiveData<List<Transaction>> =
        transactionDao.getTransactionsByCategory(categoryId)
    
    suspend fun getMainSavingsTransactions(): List<Transaction> =
        withContext(Dispatchers.IO) { transactionDao.getMainSavingsTransactions() }
    
    suspend fun getTransactionById(id: Long): Transaction? =
        withContext(Dispatchers.IO) { transactionDao.getTransactionById(id) }
    
    suspend fun insertTransaction(transaction: Transaction): Long =
        withContext(Dispatchers.IO) { transactionDao.insertTransaction(transaction) }
    
    suspend fun updateTransaction(transaction: Transaction) =
        withContext(Dispatchers.IO) { transactionDao.updateTransaction(transaction) }
    
    suspend fun deleteTransaction(transaction: Transaction) =
        withContext(Dispatchers.IO) { transactionDao.deleteTransaction(transaction) }
    
    suspend fun deleteTransactionById(id: Long) =
        withContext(Dispatchers.IO) { transactionDao.deleteTransactionById(id) }
    
    // Category operations
    fun getAllCategories(): LiveData<List<Category>> = categoryDao.getAllCategories()
    
    suspend fun getCategoryById(id: Long): Category? =
        withContext(Dispatchers.IO) { categoryDao.getCategoryById(id) }
    
    suspend fun insertCategory(category: Category): Long =
        withContext(Dispatchers.IO) { categoryDao.insertCategory(category) }
    
    suspend fun updateCategory(category: Category) =
        withContext(Dispatchers.IO) { categoryDao.updateCategory(category) }
    
    suspend fun deleteCategory(category: Category) =
        withContext(Dispatchers.IO) { categoryDao.deleteCategory(category) }
    
    suspend fun deleteCategoryById(id: Long) =
        withContext(Dispatchers.IO) { categoryDao.deleteCategoryById(id) }
    
    // Balance calculations
    suspend fun getMainSavingsBalance(): Double =
        withContext(Dispatchers.IO) { transactionDao.getMainSavingsBalance() ?: 0.0 }
    
    suspend fun getCategoryBalance(categoryId: Long): Double =
        withContext(Dispatchers.IO) { transactionDao.getCategoryBalance(categoryId) ?: 0.0 }
    
    suspend fun getTotalBalance(): Double =
        withContext(Dispatchers.IO) { transactionDao.getTotalBalance() ?: 0.0 }
    
    // Get balance for a specific target (main savings or category)
    suspend fun getBalanceForTarget(target: Transaction.TransactionTarget, categoryId: Long?): Double {
        return when (target) {
            Transaction.TransactionTarget.MAIN_SAVINGS -> getMainSavingsBalance()
            Transaction.TransactionTarget.CATEGORY -> {
                if (categoryId != null) {
                    getCategoryBalance(categoryId)
                } else {
                    0.0
                }
            }
        }
    }
}

