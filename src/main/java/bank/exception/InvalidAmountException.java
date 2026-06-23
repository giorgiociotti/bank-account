package bank.exception;

public class InvalidAmountException extends RuntimeException {
    
    private final double amount;
    
    public InvalidAmountException(double amount) {
        super("Importo non valido " + amount + ". Deve essere maggiore di zero");
        this.amount = amount;
    }
    
    public double getAmount() {
        return amount;
    }
}