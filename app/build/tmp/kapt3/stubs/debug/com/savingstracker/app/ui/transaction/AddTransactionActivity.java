package com.savingstracker.app.ui.transaction;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u001a\u001a\u00020\u000eH\u0002J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J1\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\t2\b\u0010#\u001a\u0004\u0018\u00010\u0011H\u0002\u00a2\u0006\u0002\u0010$R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/savingstracker/app/ui/transaction/AddTransactionActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/savingstracker/app/databinding/ActivityAddTransactionBinding;", "categories", "", "Lcom/savingstracker/app/data/entity/Category;", "selectedCategoryId", "", "Ljava/lang/Long;", "viewModel", "Lcom/savingstracker/app/viewmodel/TransactionViewModel;", "loadCategories", "", "observeViewModel", "transactionType", "", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onOptionsItemSelected", "", "item", "Landroid/view/MenuItem;", "saveTransaction", "setupCategorySpinner", "setupClickListeners", "setupUI", "showBalanceExceededDialog", "amount", "", "target", "Lcom/savingstracker/app/data/entity/Transaction$TransactionTarget;", "categoryId", "note", "(DLcom/savingstracker/app/data/entity/Transaction$TransactionTarget;Ljava/lang/Long;Ljava/lang/String;)V", "app_debug"})
public final class AddTransactionActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.savingstracker.app.databinding.ActivityAddTransactionBinding binding;
    private com.savingstracker.app.viewmodel.TransactionViewModel viewModel;
    @org.jetbrains.annotations.Nullable()
    private java.lang.Long selectedCategoryId;
    @org.jetbrains.annotations.NotNull()
    private java.util.List<com.savingstracker.app.data.entity.Category> categories;
    
    public AddTransactionActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupUI(java.lang.String transactionType) {
    }
    
    private final void setupClickListeners(java.lang.String transactionType) {
    }
    
    private final void observeViewModel(java.lang.String transactionType) {
    }
    
    private final void loadCategories() {
    }
    
    private final void setupCategorySpinner() {
    }
    
    private final void saveTransaction(java.lang.String transactionType) {
    }
    
    private final void showBalanceExceededDialog(double amount, com.savingstracker.app.data.entity.Transaction.TransactionTarget target, java.lang.Long categoryId, java.lang.String note) {
    }
    
    @java.lang.Override()
    public boolean onOptionsItemSelected(@org.jetbrains.annotations.NotNull()
    android.view.MenuItem item) {
        return false;
    }
}