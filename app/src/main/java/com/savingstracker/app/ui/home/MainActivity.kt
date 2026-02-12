package com.savingstracker.app.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.savingstracker.app.databinding.ActivityMainBinding
import com.savingstracker.app.ui.category.CategoryManagementActivity
import com.savingstracker.app.ui.history.TransactionHistoryActivity
import com.savingstracker.app.ui.transaction.AddTransactionActivity
import com.savingstracker.app.viewmodel.HomeViewModel
import java.util.Locale

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: HomeViewModel
    private lateinit var categoryAdapter: CategoryAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        viewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        
        setupRecyclerView()
        setupClickListeners()
        observeViewModel()
        
        // Refresh balances when returning from other activities
        viewModel.refreshBalances()
    }
    
    override fun onResume() {
        super.onResume()
        viewModel.refreshBalances()
    }
    
    private fun setupRecyclerView() {
        categoryAdapter = CategoryAdapter(emptyList())
        binding.recyclerViewCategories.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewCategories.adapter = categoryAdapter
    }
    
    private fun setupClickListeners() {
        binding.fabAddMoney.setOnClickListener {
            val intent = Intent(this, AddTransactionActivity::class.java)
            intent.putExtra("transaction_type", "ADD")
            startActivity(intent)
        }
        
        binding.fabWithdrawMoney.setOnClickListener {
            val intent = Intent(this, AddTransactionActivity::class.java)
            intent.putExtra("transaction_type", "WITHDRAW")
            startActivity(intent)
        }
        
        binding.btnTransactionHistory.setOnClickListener {
            startActivity(Intent(this, TransactionHistoryActivity::class.java))
        }
        
        binding.btnManageCategories.setOnClickListener {
            startActivity(Intent(this, CategoryManagementActivity::class.java))
        }
    }
    
    private fun observeViewModel() {
        viewModel.totalBalance.observe(this) { balance ->
            binding.tvTotalBalance.text = formatCurrency(balance)
        }
        
        viewModel.mainSavingsBalance.observe(this) { balance ->
            binding.tvMainSavingsBalance.text = formatCurrency(balance)
        }
        
        viewModel.categories.observe(this) { categories ->
            if (categories.isEmpty()) {
                binding.recyclerViewCategories.visibility = View.GONE
                binding.cardEmptyCategories.visibility = View.VISIBLE
            } else {
                binding.recyclerViewCategories.visibility = View.VISIBLE
                binding.cardEmptyCategories.visibility = View.GONE
                categoryAdapter.updateCategories(categories)
            }
        }
    }
    
    private fun formatCurrency(amount: Double): String {
        return "₹${String.format(Locale.getDefault(), "%.2f", amount)}"
    }
}

