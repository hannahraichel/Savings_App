package com.savingstracker.app.viewmodel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J7\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\u001eJ\u000e\u0010\u001f\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!J\u0018\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010$J\b\u0010%\u001a\u00020\u0014H\u0002J\u000e\u0010&\u001a\u00020\u00142\u0006\u0010 \u001a\u00020!JK\u0010\'\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00140)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140)\u00a2\u0006\u0002\u0010+R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\n\u00a8\u0006,"}, d2 = {"Lcom/savingstracker/app/viewmodel/TransactionViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "categories", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/savingstracker/app/data/entity/Category;", "getCategories", "()Landroidx/lifecycle/MutableLiveData;", "errorMessage", "", "getErrorMessage", "repository", "Lcom/savingstracker/app/data/repository/SavingsRepository;", "transactionSaved", "", "getTransactionSaved", "addTransaction", "", "amount", "", "type", "Lcom/savingstracker/app/data/entity/Transaction$TransactionType;", "target", "Lcom/savingstracker/app/data/entity/Transaction$TransactionTarget;", "categoryId", "", "note", "(DLcom/savingstracker/app/data/entity/Transaction$TransactionType;Lcom/savingstracker/app/data/entity/Transaction$TransactionTarget;Ljava/lang/Long;Ljava/lang/String;)V", "deleteTransaction", "transaction", "Lcom/savingstracker/app/data/entity/Transaction;", "getTransactionById", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadCategories", "updateTransaction", "withdrawTransaction", "onBalanceExceeded", "Lkotlin/Function0;", "onSuccess", "(DLcom/savingstracker/app/data/entity/Transaction$TransactionTarget;Ljava/lang/Long;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "app_debug"})
public final class TransactionViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.savingstracker.app.data.repository.SavingsRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.util.List<com.savingstracker.app.data.entity.Category>> categories = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> transactionSaved = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.MutableLiveData<java.lang.String> errorMessage = null;
    
    public TransactionViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<java.util.List<com.savingstracker.app.data.entity.Category>> getCategories() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getTransactionSaved() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.MutableLiveData<java.lang.String> getErrorMessage() {
        return null;
    }
    
    private final void loadCategories() {
    }
    
    public final void addTransaction(double amount, @org.jetbrains.annotations.NotNull()
    com.savingstracker.app.data.entity.Transaction.TransactionType type, @org.jetbrains.annotations.NotNull()
    com.savingstracker.app.data.entity.Transaction.TransactionTarget target, @org.jetbrains.annotations.Nullable()
    java.lang.Long categoryId, @org.jetbrains.annotations.Nullable()
    java.lang.String note) {
    }
    
    public final void withdrawTransaction(double amount, @org.jetbrains.annotations.NotNull()
    com.savingstracker.app.data.entity.Transaction.TransactionTarget target, @org.jetbrains.annotations.Nullable()
    java.lang.Long categoryId, @org.jetbrains.annotations.Nullable()
    java.lang.String note, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBalanceExceeded, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onSuccess) {
    }
    
    public final void updateTransaction(@org.jetbrains.annotations.NotNull()
    com.savingstracker.app.data.entity.Transaction transaction) {
    }
    
    public final void deleteTransaction(@org.jetbrains.annotations.NotNull()
    com.savingstracker.app.data.entity.Transaction transaction) {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object getTransactionById(long id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.savingstracker.app.data.entity.Transaction> $completion) {
        return null;
    }
}