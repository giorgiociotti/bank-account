package bank.interfaces;

import java.time.LocalDateTime;

public interface IAccount {
    void makeDeposit(double amount, LocalDateTime date, String note);
    void makeWithdrawal(double amount, LocalDateTime date, String note);
    double getBalance();
    String getAccountHistory();
}
