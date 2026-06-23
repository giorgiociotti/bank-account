package bank.model;

import java.time.LocalDateTime;

public class InterestEarningAccount extends BankAccount {
    
    private static final double INTEREST_RATE = 0.02;
    
    public InterestEarningAccount(String owner, double initialBalance) {
        super(owner, initialBalance);
    }
    
    @Override
    public void performMonthEndTransactions() {
        if (getBalance() > 0) {
            double interest = getBalance() * INTEREST_RATE;
            makeDeposit(interest, LocalDateTime.now(), "Interesse mensile (2%)");
        }
    }
}