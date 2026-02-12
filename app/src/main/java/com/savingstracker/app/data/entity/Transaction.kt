package com.savingstracker.app.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Double,
    val type: TransactionType,
    val target: TransactionTarget,
    val categoryId: Long? = null, // null for main savings, category ID for categories
    val note: String? = null,
    val dateTime: Long = System.currentTimeMillis()
) {
    enum class TransactionType {
        ADD, WITHDRAW
    }
    
    enum class TransactionTarget {
        MAIN_SAVINGS, CATEGORY
    }
}

