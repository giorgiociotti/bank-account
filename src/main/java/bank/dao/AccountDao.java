package bank.dao;

import bank.model.BankAccount;

import java.util.List;
import java.util.Optional;

public interface AccountDao {
    void save(BankAccount account);
    Optional<BankAccount> findByAccountNumber(Long accountNumber);
    List<BankAccount> findByOwner(String owner);
    List<BankAccount> findAll();
    void deleteByAccountNumber(Long accountNumber);
}
