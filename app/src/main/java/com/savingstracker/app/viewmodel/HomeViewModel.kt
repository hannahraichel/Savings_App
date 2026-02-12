package com.savingstracker.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.savingstracker.app.data.database.SavingsDatabase
import com.savingstracker.app.data.entity.Category
import com.savingstracker.app.data.entity.Transaction
import com.savingstracker.app.data.repository.SavingsRepository
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: SavingsRepository
    
    val totalBalance = MutableLiveData<Double>(0.0)
    val mainSavingsBalance = MutableLiveData<Double>(0.0)
    val categories = MutableLiveData<List<CategoryWithBalance>>()
    
    init {
        val database = SavingsDatabase.getDatabase(application)
        repository = SavingsRepository(
            database.transactionDao(),
            database.categoryDao()
        )
        loadBalances()
        loadCategories()
    }
    
    private fun loadBalances() {
        viewModelScope.launch {
            totalBalance.value = repository.getTotalBalance()
            mainSavingsBalance.value = repository.getMainSavingsBalance()
        }
    }
    
    private var categoriesObserver: androidx.lifecycle.Observer<List<Category>>? = null
    
    private fun loadCategories() {
        categoriesObserver?.let { observer ->
            repository.getAllCategories().removeObserver(observer)
        }
        
        val observer = androidx.lifecycle.Observer<List<Category>> { categoryList ->
            viewModelScope.launch {
                val categoriesWithBalance = categoryList.map { category ->
                    val balance = repository.getCategoryBalance(category.id)
                    CategoryWithBalance(category, balance)
                }
                categories.postValue(categoriesWithBalance)
                
                // Refresh total balance when categories update
                loadBalances()
            }
        }
        
        categoriesObserver = observer
        repository.getAllCategories().observeForever(observer)
    }
    
    fun refreshBalances() {
        loadBalances()
        loadCategories()
    }
    
    data class CategoryWithBalance(
        val category: Category,
        val balance: Double
    )
}

