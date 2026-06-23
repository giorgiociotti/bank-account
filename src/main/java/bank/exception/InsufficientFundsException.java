package bank.exception;

public class InsufficientFundsException extends RuntimeException {
    
    private final double currentBalance;
    private final double amountRequested;
    private final double minimumBalance;
    
    public InsufficientFundsException(double currentBalance, double amountRequested, double minimumBalance) {
        super(String.format(
                "Fondi insufficienti: saldo attuale %.2f, prelievo richiesto %.2f, minimo consentito %.2f.",
                currentBalance, amountRequested, minimumBalance
        ));
        this.currentBalance = currentBalance;
        this.amountRequested = amountRequested;
        this.minimumBalance = minimumBalance;
    }
    
    public double getCurrentBalance() { return currentBalance; }
    public double getAmountRequested() { return amountRequested; }
    public double getMinimumBalance() { return minimumBalance; }
}