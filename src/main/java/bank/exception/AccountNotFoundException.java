package bank.exception;

public class AccountNotFoundException extends RuntimeException {
    
    private final Long accountNumber;
    
    public AccountNotFoundException(Long accountNumber) {
        super("Nessun conto trovato con numero: " + accountNumber);
        this.accountNumber = accountNumber;
    }
    
    public Long getAccountNumber() {
        return accountNumber;
    }
}