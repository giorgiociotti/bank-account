package bank.app;

import bank.dao.memory.InMemoryAccountDao;
import bank.model.*;
import bank.service.BankService;

import java.time.LocalDateTime;
import java.util.List;
import bank.exception.AccountNotFoundException;
import bank.exception.InsufficientFundsException;
import bank.exception.InvalidAmountException;

public class Main {

    public static void main(String[] args) {

        // 1. Creazione DAO e Service
        InMemoryAccountDao dao = new InMemoryAccountDao();
        BankService bankService = new BankService(dao);

        // 2. Creazione dei conti
        InterestEarningAccount alice = new InterestEarningAccount("Alice", 1000);
        LineOfCreditAccount bob   = new LineOfCreditAccount("Bob", 0, -500);
        GiftCardAccount charlie   = new GiftCardAccount("Charlie", 50, 20);
        InterestEarningAccount alice2 = new InterestEarningAccount("Alice", 500);

        // 3. Aggiunta tramite BankService
        bankService.addAccount(alice);
        bankService.addAccount(bob);
        bankService.addAccount(charlie);
        bankService.addAccount(alice2);

        // 4. Depositi
        alice.makeDeposit(200, LocalDateTime.now(), "Stipendio");
        bob.makeDeposit(100, LocalDateTime.now(), "Ricarica");

        // 5. Prelievi
        alice.makeWithdrawal(150, LocalDateTime.now(), "Spesa supermercato");
        charlie.makeWithdrawal(30, LocalDateTime.now(), "Acquisto online");

        // Bob va in negativo (nei limiti della linea di credito)
        bob.makeWithdrawal(80, LocalDateTime.now(), "Prelievo contante");

        // 6. Ricerca per numero
        Long aliceAccountNumber = alice.getAccountNumber();
        System.out.println("=== Ricerca conto per numero: " + aliceAccountNumber + " ===");
        BankAccount found = bankService.getAccountByNumber(aliceAccountNumber);
        System.out.println("Trovato: " + found.getOwner() + " - saldo: " + found.getBalance());
        System.out.println();

        // 7. Ricerca per titolare
        System.out.println("=== Conti intestati ad Alice ===");
        List<BankAccount> aliceAccounts = bankService.getAccountsByOwner("Alice");
        for (BankAccount a : aliceAccounts) {
            System.out.println("  Conto " + a.getAccountNumber() + " - saldo: " + a.getBalance());
        }
        System.out.println();

        // 8. Cronologia prima del fine mese
        System.out.println("=== Cronologia Alice (prima del fine mese) ===");
        System.out.println(alice.getAccountHistory());

        // 9. Operazioni di fine mese (polimorfismo)
        System.out.println("=== Esecuzione operazioni di fine mese ===");
        bankService.performMonthEnd();
        System.out.println("Fine mese completato.\n");

        // 10. Cronologia dopo il fine mese
        System.out.println("=== Cronologia Alice (dopo il fine mese) ===");
        System.out.println(alice.getAccountHistory());

        System.out.println("=== Cronologia Bob (dopo il fine mese) ===");
        System.out.println(bob.getAccountHistory());

        // 11. Report complessivo
        System.out.println(bankService.generateBankReport());

        // 12. Gestione eccezioni
        System.out.println("=== Test gestione eccezioni ===");
        
        try {
            alice.makeDeposit(-100, LocalDateTime.now(), "Deposito negativo");
        } catch (InvalidAmountException e) {
            System.out.println("InvalidAmountException: " + e.getMessage());
            System.out.println("importo ricevuto " + e.getAmount());
        }
        
        try {
            charlie.makeWithdrawal(200, LocalDateTime.now(), "Prelievo eccessivo");
        } catch (InsufficientFundsException e) {
            System.out.println("InsufficientFundsException " + e.getMessage());
            System.out.println("saldo " + e.getCurrentBalance() + ", richiesto: " + e.getAmountRequested() + ", minimo: " + e.getMinimumBalance());
        }
        
        try {
            bankService.getAccountByNumber(9999999L);
        } catch (AccountNotFoundException e) {
            System.out.println("AccountNotFoundException " + e.getMessage());
            System.out.println("numero cercato " + e.getAccountNumber());
        }
    }
}
