package bank.model;

import java.time.LocalDateTime;

public class GiftCardAccount extends BankAccount {
    
    private final double monthlyDeposit;
    
    public GiftCardAccount(String owner, double initialBalance,
                           double monthlyDeposit) {
        super(owner, initialBalance);
        this.monthlyDeposit = monthlyDeposit;
    }
    
    @Override
    public void performMonthEndTransactions() {
        if (monthlyDeposit > 0) {
            makeDeposit(monthlyDeposit, LocalDateTime.now(),
                    "Ricarica mensile gift card");
        }
    }
}