package com.savingstracker.app.data.database

import androidx.room.TypeConverter
import com.savingstracker.app.data.entity.Transaction

class Converters {
    
    @TypeConverter
    fun fromTransactionType(type: Transaction.TransactionType): String {
        return type.name
    }
    
    @TypeConverter
    fun toTransactionType(type: String): Transaction.TransactionType {
        return Transaction.TransactionType.valueOf(type)
    }
    
    @TypeConverter
    fun fromTransactionTarget(target: Transaction.TransactionTarget): String {
        return target.name
    }
    
    @TypeConverter
    fun toTransactionTarget(target: String): Transaction.TransactionTarget {
        return Transaction.TransactionTarget.valueOf(target)
    }
}

