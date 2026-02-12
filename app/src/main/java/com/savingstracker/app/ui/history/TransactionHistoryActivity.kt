package com.savingstracker.app.ui.history

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.savingstracker.app.R
import com.savingstracker.app.databinding.ActivityTransactionHistoryBinding
import com.savingstracker.app.ui.transaction.EditTransactionActivity
import com.savingstracker.app.viewmodel.HistoryViewModel
import kotlinx.coroutines.launch

class TransactionHistoryActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityTransactionHistoryBinding
    private lateinit var viewModel: HistoryViewModel
    private lateinit var adapter: TransactionAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTransactionHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
        supportActionBar?.title = getString(R.string.transaction_history)
        
        viewModel = ViewModelProvider(this)[HistoryViewModel::class.java]
        
        setupRecyclerView()
        observeViewModel()
    }
    
    private fun setupRecyclerView() {
        adapter = TransactionAdapter(
            transactions = emptyList(),
            onEditClick = { transaction ->
                // Edit transaction
                val intent = Intent(this, EditTransactionActivity::class.java)
                intent.putExtra("transaction_id", transaction.id)
                startActivity(intent)
            },
            onDeleteClick = { transaction ->
                // Delete transaction
                showDeleteDialog(transaction)
            }
        )
        
        binding.recyclerViewTransactions.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewTransactions.adapter = adapter
    }
    
    private fun observeViewModel() {
        viewModel.transactions.observe(this) { transactions ->
            if (transactions.isEmpty()) {
                binding.recyclerViewTransactions.visibility = android.view.View.GONE
                binding.cardEmptyTransactions.visibility = android.view.View.VISIBLE
            } else {
                binding.recyclerViewTransactions.visibility = android.view.View.VISIBLE
                binding.cardEmptyTransactions.visibility = android.view.View.GONE
                adapter.updateTransactions(transactions)
            }
        }
    }
    
    private fun showDeleteDialog(transaction: com.savingstracker.app.data.entity.Transaction) {
        AlertDialog.Builder(this)
            .setTitle(R.string.delete_transaction)
            .setMessage(R.string.delete_confirmation)
            .setPositiveButton(R.string.yes) { _, _ ->
                viewModel.deleteTransaction(transaction)
                Toast.makeText(this, R.string.transaction_deleted, Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton(R.string.no, null)
            .show()
    }
    
    override fun onResume() {
        super.onResume()
        // Refresh transactions when returning from edit screen
        observeViewModel()
    }
    
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}

