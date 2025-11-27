package finance.service;

import finance.exception.AccountNotEmptyException;
import finance.exception.AccountNotFoundException;
import finance.exception.InsufficientFundsException;
import finance.model.Account;
import finance.model.Operation;
import java.math.BigDecimal;
import java.util.List;

public interface WalletService {
    Account createAccount(String name, BigDecimal initialBalance);
    void deleteAccount(String accountId) throws AccountNotFoundException, AccountNotEmptyException;
    List<Account> getAllAccounts();
    Account getAccount(String accountId) throws AccountNotFoundException;

    void addIncome(String accountId, BigDecimal amount, String category, String description) throws AccountNotFoundException;
    void addExpense(String accountId, BigDecimal amount, String category, String description) throws AccountNotFoundException, InsufficientFundsException;
    void transfer(String fromAccountId, String toAccountId, BigDecimal amount, String description) throws AccountNotFoundException, InsufficientFundsException;

    List<Operation> getHistory();
    List<Operation> getHistory(String accountId) throws AccountNotFoundException;
}
