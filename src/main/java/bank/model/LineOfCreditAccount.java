package bank.model;

import java.time.LocalDateTime;

public class LineOfCreditAccount extends BankAccount {
    
    private static final double INTEREST_RATE = 0.07;
    
    public LineOfCreditAccount(String owner, double initialBalance,
                               double minimumBalance) {
        super(owner, initialBalance, minimumBalance);
    }
    
    @Override
    public void performMonthEndTransactions() {
        if (getBalance() < 0) {
            double interest = Math.abs(getBalance()) * INTEREST_RATE;
            makeWithdrawal(interest, LocalDateTime.now(),
                    "Interesse mensile su linea di credito (7%)");
        }
    }
}