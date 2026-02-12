package com.savingstracker.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.savingstracker.app.data.database.SavingsDatabase
import com.savingstracker.app.data.entity.Category
import com.savingstracker.app.data.repository.SavingsRepository
import kotlinx.coroutines.launch

class CategoryViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: SavingsRepository
    
    val categories: LiveData<List<Category>>
    val categorySaved = MutableLiveData<Boolean>()
    val errorMessage = MutableLiveData<String>()
    
    init {
        val database = SavingsDatabase.getDatabase(application)
        repository = SavingsRepository(
            database.transactionDao(),
            database.categoryDao()
        )
        categories = repository.getAllCategories()
    }
    
    fun insertCategory(name: String, description: String?) {
        if (name.isBlank()) {
            errorMessage.value = "Category name cannot be empty"
            return
        }
        
        viewModelScope.launch {
            try {
                val category = Category(
                    name = name.trim(),
                    description = description?.trim()
                )
                repository.insertCategory(category)
                categorySaved.value = true
            } catch (e: Exception) {
                errorMessage.value = "Failed to save category: ${e.message}"
            }
        }
    }
    
    fun updateCategory(category: Category) {
        if (category.name.isBlank()) {
            errorMessage.value = "Category name cannot be empty"
            return
        }
        
        viewModelScope.launch {
            try {
                repository.updateCategory(category)
                categorySaved.value = true
            } catch (e: Exception) {
                errorMessage.value = "Failed to update category: ${e.message}"
            }
        }
    }
    
    fun deleteCategory(category: Category) {
        viewModelScope.launch {
            try {
                repository.deleteCategory(category)
                categorySaved.value = true
            } catch (e: Exception) {
                errorMessage.value = "Failed to delete category: ${e.message}"
            }
        }
    }
    
    suspend fun getCategoryById(id: Long): Category? {
        return repository.getCategoryById(id)
    }
}

