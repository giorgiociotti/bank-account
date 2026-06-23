package bank.service;

import bank.dao.AccountDao;
import bank.model.BankAccount;
import bank.exception.AccountNotFoundException;

import java.util.List;

public class BankService {

    private final AccountDao accountDao;

    public BankService(AccountDao accountDao) {
        this.accountDao = accountDao;
    }

    public void addAccount(BankAccount account) {
        accountDao.save(account);
    }

    public BankAccount getAccountByNumber(Long accountNumber) {
        return accountDao.findByAccountNumber(accountNumber)
                       .orElseThrow(() -> new AccountNotFoundException(accountNumber));
    }

    public List<BankAccount> getAccountsByOwner(String owner) {
        return accountDao.findByOwner(owner);
    }

    public void performMonthEnd() {
        for (BankAccount account : accountDao.findAll()) {
            account.performMonthEndTransactions();
        }
    }

    public String generateBankReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("REPORT COMPLESSIVO DELLA BANCA");
        

        for (BankAccount account : accountDao.findAll()) {
            sb.append(account.generateMonthlyReport());
            sb.append("\n");
        }
        return sb.toString();
    }
}
