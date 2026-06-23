package bank.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private final double amount;
    private final LocalDateTime date;
    private final String notes;

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Transaction(double amount, LocalDateTime date, String notes) {
        this.amount = amount;
        this.date = date;
        this.notes = notes;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public String getNotes() {
        return notes;
    }

    @Override
    public String toString() {
        String sign = amount >= 0 ? "+" : "";
        return date.format(FORMATTER) + " | " + sign + amount + " | " + notes;
    }
}