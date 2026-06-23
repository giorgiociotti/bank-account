package bank.model;

import bank.interfaces.IAccount;
import bank.interfaces.IMonthEndProcess;
import bank.interfaces.IReportable;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import bank.exception.InvalidAmountException;
import bank.exception.InsufficientFundsException;

public abstract class BankAccount implements IAccount, IMonthEndProcess, IReportable {

    private static Long numberSeed = 1000000000L;

    private final Long accountNumber;
    private String owner;
    private final double minimumBalance;
    private List<Transaction> allTransactions;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    // Constructor chaining: standard account (minimumBalance = 0)
    public BankAccount(String owner, double initialBalance) {
        this(owner, initialBalance, 0);
    }

    // Full constructor used by subclasses with custom minimumBalance
    public BankAccount(String owner, double initialBalance, double minimumBalance) {
        this.accountNumber = numberSeed;
        numberSeed++;

        this.owner = owner;
        this.minimumBalance = minimumBalance;
        this.allTransactions = new ArrayList<>();

        if (initialBalance < minimumBalance) {
            throw new IllegalArgumentException(
                "Il saldo iniziale (" + initialBalance + ") non può essere inferiore al saldo minimo consentito (" + minimumBalance + ")"
            );
        }

        if (initialBalance != 0) {
            allTransactions.add(new Transaction(initialBalance, LocalDateTime.now(), "Saldo iniziale"));
        }
    }

    //  IAccount

    @Override
    public void makeDeposit(double amount, LocalDateTime date, String note) {
        if (amount <= 0) {
            throw new InvalidAmountException(amount);
        }
        allTransactions.add(new Transaction(amount, date, note));
    }

    @Override
    public void makeWithdrawal(double amount, LocalDateTime date, String note) {
        if (amount <= 0) {
            throw new InvalidAmountException(amount);        }
        if (getBalance() - amount < minimumBalance) {
            throw new InsufficientFundsException(getBalance(), amount, minimumBalance);
        }
        allTransactions.add(new Transaction(-amount, date, note));
    }

    @Override
    public double getBalance() {
        return allTransactions.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    @Override
    public String getAccountHistory() {
        StringBuilder sb = new StringBuilder();
        sb.append("Conto: ").append(accountNumber).append("\n");
        sb.append("Titolare: ").append(owner).append("\n");
        sb.append(String.format("%-20s %-12s %-12s %s%n", "Data", "Importo", "Saldo", "Note"));
        sb.append("-".repeat(70)).append("\n");

        double runningBalance = 0;
        for (Transaction t : allTransactions) {
            runningBalance += t.getAmount();
            String sign = t.getAmount() >= 0 ? "+" : "";
            sb.append(String.format("%-20s %-12s %-12s %s%n",
                t.getDate().format(FORMATTER),
                sign + t.getAmount(),
                runningBalance,
                t.getNotes()
            ));
        }
        return sb.toString();
    }

    //  IReportable
    @Override
    public String generateMonthlyReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("Report mensile");
        sb.append("Numero conto ").append(accountNumber).append("\n");
        sb.append("Titolare  ").append(owner).append("\n");
        sb.append("Tipo conto ").append(this.getClass().getSimpleName()).append("\n");
        sb.append("Saldo attuale ").append(getBalance()).append("\n");
        sb.append("Cronologia transazioni");
        sb.append(getAccountHistory());
        return sb.toString();
    }

    //  IMonthEndProcess (abstract)

    @Override
    public abstract void performMonthEndTransactions();

    //  Getters

    public Long getAccountNumber() {
        return accountNumber;
    }

    public String getOwner() {
        return owner;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }
}
