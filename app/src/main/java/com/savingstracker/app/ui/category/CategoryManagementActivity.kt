package com.savingstracker.app.ui.category

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.savingstracker.app.R
import com.savingstracker.app.data.entity.Category
import com.savingstracker.app.databinding.ActivityCategoryManagementBinding
import com.savingstracker.app.databinding.DialogCreateCategoryBinding
import com.savingstracker.app.viewmodel.CategoryViewModel

class CategoryManagementActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityCategoryManagementBinding
    private lateinit var viewModel: CategoryViewModel
    private lateinit var adapter: CategoryAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCategoryManagementBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = getString(R.string.manage_categories)
        
        viewModel = ViewModelProvider(this)[CategoryViewModel::class.java]
        
        setupRecyclerView()
        setupClickListeners()
        observeViewModel()
    }
    
    private fun setupRecyclerView() {
        adapter = CategoryAdapter(emptyList()) { category ->
            // Edit category (for now, just show delete option)
            showDeleteDialog(category)
        }
        
        binding.recyclerViewCategories.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewCategories.adapter = adapter
    }
    
    private fun setupClickListeners() {
        binding.fabAddCategory.setOnClickListener {
            showCreateCategoryDialog()
        }
    }
    
    private fun observeViewModel() {
        viewModel.categories.observe(this) { categories ->
            if (categories.isEmpty()) {
                binding.recyclerViewCategories.visibility = View.GONE
                binding.cardEmptyCategories.visibility = View.VISIBLE
            } else {
                binding.recyclerViewCategories.visibility = View.VISIBLE
                binding.cardEmptyCategories.visibility = View.GONE
                adapter.updateCategories(categories)
            }
        }
        
        viewModel.categorySaved.observe(this) { saved ->
            if (saved) {
                Toast.makeText(this, R.string.category_created, Toast.LENGTH_SHORT).show()
            }
        }
        
        viewModel.errorMessage.observe(this) { error ->
            if (error != null) {
                Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            }
        }
    }
    
    private fun showCreateCategoryDialog() {
        val dialogBinding = DialogCreateCategoryBinding.inflate(LayoutInflater.from(this))
        
        val dialog = MaterialAlertDialogBuilder(this)
            .setTitle(R.string.create_category)
            .setView(dialogBinding.root)
            .setPositiveButton(R.string.save) { _, _ ->
                val name = dialogBinding.etCategoryName.text.toString().trim()
                val description = dialogBinding.etCategoryDescription.text.toString().trim().takeIf { it.isNotEmpty() }
                
                if (name.isNotEmpty()) {
                    viewModel.insertCategory(name, description)
                } else {
                    Toast.makeText(this, R.string.error_empty_category_name, Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }
    
    private fun showDeleteDialog(category: Category) {
        AlertDialog.Builder(this)
            .setTitle(R.string.delete_category)
            .setMessage(R.string.delete_category_confirmation)
            .setPositiveButton(R.string.yes) { _, _ ->
                viewModel.deleteCategory(category)
                Toast.makeText(this, R.string.category_deleted, Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(R.string.no, null)
            .show()
    }
    
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}

