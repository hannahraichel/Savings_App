package com.savingstracker.app.ui.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.savingstracker.app.R
import com.savingstracker.app.viewmodel.HomeViewModel
import java.util.Locale

class CategoryAdapter(
    private var categories: List<HomeViewModel.CategoryWithBalance>
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {
    
    class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val nameTextView: TextView = itemView.findViewById(R.id.tvCategoryName)
        val balanceTextView: TextView = itemView.findViewById(R.id.tvCategoryBalance)
        val descriptionTextView: TextView = itemView.findViewById(R.id.tvCategoryDescription)
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val categoryWithBalance = categories[position]
        holder.nameTextView.text = categoryWithBalance.category.name
        
        // Format balance with ₹ symbol
        val balanceText = "₹${String.format(Locale.getDefault(), "%.2f", categoryWithBalance.balance)}"
        holder.balanceTextView.text = balanceText
        
        // Show description if available
        if (categoryWithBalance.category.description != null && categoryWithBalance.category.description.isNotEmpty()) {
            holder.descriptionTextView.text = categoryWithBalance.category.description
            holder.descriptionTextView.visibility = View.VISIBLE
        } else {
            holder.descriptionTextView.visibility = View.GONE
        }
    }
    
    override fun getItemCount(): Int = categories.size
    
    fun updateCategories(newCategories: List<HomeViewModel.CategoryWithBalance>) {
        categories = newCategories
        notifyDataSetChanged()
    }
}

