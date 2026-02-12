package com.savingstracker.app.ui.history

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton
import com.savingstracker.app.R
import com.savingstracker.app.data.entity.Transaction
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TransactionAdapter(
    private var transactions: List<Transaction>,
    private val onEditClick: (Transaction) -> Unit,
    private val onDeleteClick: (Transaction) -> Unit
) : RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {
    
    private val dateFormatter = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
    
    class TransactionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val amountTextView: TextView = itemView.findViewById(R.id.tvTransactionAmount)
        val typeTextView: TextView = itemView.findViewById(R.id.tvTransactionType)
        val targetTextView: TextView = itemView.findViewById(R.id.tvTransactionTarget)
        val noteTextView: TextView = itemView.findViewById(R.id.tvTransactionNote)
        val dateTextView: TextView = itemView.findViewById(R.id.tvTransactionDate)
        val btnEdit: MaterialButton = itemView.findViewById(R.id.btnEdit)
        val btnDelete: MaterialButton = itemView.findViewById(R.id.btnDelete)
        val divider: View = itemView.findViewById(R.id.divider)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_transaction, parent, false)
        return TransactionViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        val transaction = transactions[position]
        
        val context = holder.itemView.context
        val isAdd = transaction.type == Transaction.TransactionType.ADD
        val amount = transaction.amount
        
        // Format amount with ₹ symbol
        val amountText = if (isAdd) {
            "+₹${String.format(Locale.getDefault(), "%.2f", amount)}"
        } else {
            "-₹${String.format(Locale.getDefault(), "%.2f", amount)}"
        }
        holder.amountTextView.text = amountText
        holder.amountTextView.setTextColor(
            context.getColor(
                if (isAdd) {
                    R.color.add_color
                } else {
                    R.color.withdraw_color
                }
            )
        )
        
        // Update type badge with colored background
        holder.typeTextView.text = transaction.type.name
        val badgeDrawable = context.getDrawable(
            if (isAdd) {
                R.drawable.transaction_type_badge_add
            } else {
                R.drawable.transaction_type_badge_withdraw
            }
        )
        holder.typeTextView.background = badgeDrawable
        holder.typeTextView.setTextColor(
            context.getColor(
                if (isAdd) {
                    R.color.add_color
                } else {
                    R.color.withdraw_color
                }
            )
        )
        
        holder.targetTextView.text = when (transaction.target) {
            Transaction.TransactionTarget.MAIN_SAVINGS -> context.getString(R.string.main_savings)
            Transaction.TransactionTarget.CATEGORY -> context.getString(R.string.category)
        }
        
        // Show/hide note and divider
        if (transaction.note != null && transaction.note.isNotEmpty()) {
            holder.noteTextView.text = transaction.note
            holder.noteTextView.visibility = View.VISIBLE
            holder.divider.visibility = View.VISIBLE
        } else {
            holder.noteTextView.visibility = View.GONE
            holder.divider.visibility = View.GONE
        }
        
        holder.dateTextView.text = dateFormatter.format(Date(transaction.dateTime))
        
        holder.btnEdit.setOnClickListener {
            onEditClick(transaction)
        }
        
        holder.btnDelete.setOnClickListener {
            onDeleteClick(transaction)
        }
    }
    
    override fun getItemCount(): Int = transactions.size
    
    fun updateTransactions(newTransactions: List<Transaction>) {
        transactions = newTransactions
        notifyDataSetChanged()
    }
}

