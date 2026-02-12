package com.savingstracker.app.ui.transaction

import android.os.Bundle
import android.view.MenuItem
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.savingstracker.app.R
import com.savingstracker.app.data.entity.Category
import com.savingstracker.app.data.entity.Transaction
import com.savingstracker.app.databinding.ActivityEditTransactionBinding
import com.savingstracker.app.viewmodel.TransactionViewModel
import kotlinx.coroutines.launch

class EditTransactionActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityEditTransactionBinding
    private lateinit var viewModel: TransactionViewModel
    private var transactionId: Long = -1
    private var transaction: Transaction? = null
    private var categories: List<Category> = emptyList()
    private var selectedCategoryId: Long? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditTransactionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = getString(R.string.edit_transaction)
        
        transactionId = intent.getLongExtra("transaction_id", -1)
        
        viewModel = ViewModelProvider(this)[TransactionViewModel::class.java]
        
        setupClickListeners()
        observeViewModel()
        loadTransaction()
        loadCategories()
    }
    
    private fun setupClickListeners() {
        binding.btnSave.setOnClickListener {
            saveTransaction()
        }
        
        binding.btnCancel.setOnClickListener {
            finish()
        }
        
        binding.radioGroupTarget.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.radioMainSavings) {
                binding.layoutCategory.visibility = android.view.View.GONE
                selectedCategoryId = null
            } else {
                binding.layoutCategory.visibility = android.view.View.VISIBLE
            }
        }
        
        binding.spinnerCategory.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: android.view.View?, position: Int, id: Long) {
                if (position > 0) {
                    selectedCategoryId = categories[position - 1].id
                } else {
                    selectedCategoryId = null
                }
            }
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        }
    }
    
    private fun observeViewModel() {
        viewModel.transactionSaved.observe(this) { saved ->
            if (saved) {
                Toast.makeText(this, R.string.transaction_updated, Toast.LENGTH_SHORT).show()
                finish()
            }
        }
        
        viewModel.errorMessage.observe(this) { error ->
            if (error != null) {
                Toast.makeText(this, error, Toast.LENGTH_LONG).show()
            }
        }
        
        viewModel.categories.observe(this) { categoryList ->
            categories = categoryList
            setupCategorySpinner()
            populateFields()
        }
    }
    
    private fun loadTransaction() {
        lifecycleScope.launch {
            transaction = viewModel.getTransactionById(transactionId)
            if (transaction != null) {
                populateFields()
            } else {
                Toast.makeText(this@EditTransactionActivity, "Transaction not found", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
    
    private fun loadCategories() {
        viewModel.categories.observe(this) { categoryList ->
            categories = categoryList
            setupCategorySpinner()
        }
    }
    
    private fun setupCategorySpinner() {
        val categoryNames = mutableListOf(getString(R.string.select_category))
        categoryNames.addAll(categories.map { it.name })
        
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categoryNames)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = adapter
    }
    
    private fun populateFields() {
        transaction?.let { trans ->
            binding.etAmount.setText(trans.amount.toString())
            
            if (trans.type == Transaction.TransactionType.ADD) {
                binding.radioGroupType.check(R.id.radioAdd)
            } else {
                binding.radioGroupType.check(R.id.radioWithdraw)
            }
            
            if (trans.target == Transaction.TransactionTarget.MAIN_SAVINGS) {
                binding.radioGroupTarget.check(R.id.radioMainSavings)
                binding.layoutCategory.visibility = android.view.View.GONE
            } else {
                binding.radioGroupTarget.check(R.id.radioCategory)
                binding.layoutCategory.visibility = android.view.View.VISIBLE
                
                trans.categoryId?.let { catId ->
                    val categoryIndex = categories.indexOfFirst { it.id == catId }
                    if (categoryIndex >= 0) {
                        binding.spinnerCategory.setSelection(categoryIndex + 1)
                        selectedCategoryId = catId
                    }
                }
            }
            
            trans.note?.let {
                binding.etNote.setText(it)
            }
        }
    }
    
    private fun saveTransaction() {
        val amountText = binding.etAmount.text.toString().trim()
        
        if (amountText.isEmpty()) {
            Toast.makeText(this, R.string.error_empty_amount, Toast.LENGTH_SHORT).show()
            return
        }
        
        val amount = amountText.toDoubleOrNull()
        if (amount == null || amount <= 0) {
            Toast.makeText(this, R.string.error_invalid_amount, Toast.LENGTH_SHORT).show()
            return
        }
        
        val type = if (binding.radioAdd.isChecked) {
            Transaction.TransactionType.ADD
        } else {
            Transaction.TransactionType.WITHDRAW
        }
        
        val target = if (binding.radioMainSavings.isChecked) {
            Transaction.TransactionTarget.MAIN_SAVINGS
        } else {
            if (selectedCategoryId == null) {
                Toast.makeText(this, R.string.select_category, Toast.LENGTH_SHORT).show()
                return
            }
            Transaction.TransactionTarget.CATEGORY
        }
        
        val note = binding.etNote.text.toString().trim().takeIf { it.isNotEmpty() }
        
        transaction?.let { trans ->
            val updatedTransaction = trans.copy(
                amount = amount,
                type = type,
                target = target,
                categoryId = selectedCategoryId,
                note = note
            )
            viewModel.updateTransaction(updatedTransaction)
        }
    }
    
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}

