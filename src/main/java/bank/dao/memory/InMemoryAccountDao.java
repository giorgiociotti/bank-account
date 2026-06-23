package bank.dao.memory;

import bank.dao.AccountDao;
import bank.model.BankAccount;

import java.util.*;

public class InMemoryAccountDao implements AccountDao {

    private final Map<Long, BankAccount> accountsByNumber = new HashMap<>();
    private final Map<String, List<BankAccount>> accountsByOwner = new HashMap<>();

    @Override
    public void save(BankAccount account) {
        accountsByNumber.put(account.getAccountNumber(), account);
        accountsByOwner
                .computeIfAbsent(account.getOwner(), k -> new ArrayList<>())
                .add(account);
    }

    @Override
    public Optional<BankAccount> findByAccountNumber(Long accountNumber) {
        return Optional.ofNullable(accountsByNumber.get(accountNumber));
    }

    @Override
    public List<BankAccount> findByOwner(String owner) {
        return accountsByOwner.getOrDefault(owner, Collections.emptyList());
    }

    @Override
    public List<BankAccount> findAll() {
        return new ArrayList<>(accountsByNumber.values());
    }

    @Override
    public void deleteByAccountNumber(Long accountNumber) {
        BankAccount account = accountsByNumber.remove(accountNumber);
        if (account == null) {
            throw new IllegalArgumentException("Conto non trovato " + accountNumber);
        }
        List<BankAccount> ownerAccounts = accountsByOwner.get(account.getOwner());
        if (ownerAccounts != null) {
            ownerAccounts.remove(account);
            if (ownerAccounts.isEmpty()) {
                accountsByOwner.remove(account.getOwner());
            }
        }
    }
}
