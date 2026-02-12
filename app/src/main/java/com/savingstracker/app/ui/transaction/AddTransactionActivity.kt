package com.savingstracker.app.ui.transaction

import android.app.AlertDialog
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
import com.savingstracker.app.databinding.ActivityAddTransactionBinding
import com.savingstracker.app.viewmodel.TransactionViewModel
import kotlinx.coroutines.launch

class AddTransactionActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAddTransactionBinding
    private lateinit var viewModel: TransactionViewModel
    private var selectedCategoryId: Long? = null
    private var categories: List<Category> = emptyList()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddTransactionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        
        viewModel = ViewModelProvider(this)[TransactionViewModel::class.java]
        
        val transactionType = intent.getStringExtra("transaction_type") ?: "ADD"
        setupUI(transactionType)
        setupClickListeners(transactionType)
        observeViewModel(transactionType)
        
        loadCategories()
    }
    
    private fun setupUI(transactionType: String) {
        if (transactionType == "ADD") {
            supportActionBar?.title = getString(R.string.add_money)
            binding.btnSave.text = getString(R.string.add)
        } else {
            supportActionBar?.title = getString(R.string.withdraw_money)
            binding.btnSave.text = getString(R.string.withdraw)
        }
    }
    
    private fun setupClickListeners(transactionType: String) {
        binding.btnSave.setOnClickListener {
            saveTransaction(transactionType)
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
    
    private fun observeViewModel(transactionType: String) {
        viewModel.transactionSaved.observe(this) { saved ->
            if (saved) {
                Toast.makeText(this, R.string.transaction_saved, Toast.LENGTH_SHORT).show()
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
    
    private fun saveTransaction(transactionType: String) {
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
        
        if (transactionType == "ADD") {
            viewModel.addTransaction(
                amount = amount,
                type = Transaction.TransactionType.ADD,
                target = target,
                categoryId = selectedCategoryId,
                note = note
            )
        } else {
            viewModel.withdrawTransaction(
                amount = amount,
                target = target,
                categoryId = selectedCategoryId,
                note = note,
                onBalanceExceeded = {
                    showBalanceExceededDialog(amount, target, selectedCategoryId, note)
                },
                onSuccess = {
                    // Transaction saved successfully
                }
            )
        }
    }
    
    private fun showBalanceExceededDialog(amount: Double, target: Transaction.TransactionTarget, categoryId: Long?, note: String?) {
        AlertDialog.Builder(this)
            .setTitle(R.string.balance_exceeded_warning)
            .setMessage(getString(R.string.balance_exceeded_warning))
            .setPositiveButton(R.string.continue_anyway) { _, _ ->
                viewModel.addTransaction(
                    amount = amount,
                    type = Transaction.TransactionType.WITHDRAW,
                    target = target,
                    categoryId = categoryId,
                    note = note
                )
            }
            .setNegativeButton(R.string.cancel, null)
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

