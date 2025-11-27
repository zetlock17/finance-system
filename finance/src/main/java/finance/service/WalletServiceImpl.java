package finance.service;

import finance.exception.AccountNotEmptyException;
import finance.exception.AccountNotFoundException;
import finance.exception.InsufficientFundsException;
import finance.exception.ValidationException;
import finance.model.Account;
import finance.model.Expense;
import finance.model.Income;
import finance.model.Operation;
import finance.model.Transfer;
import finance.storage.Storage;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class WalletServiceImpl implements WalletService {
    private final Storage storage;

    public WalletServiceImpl(Storage storage) {
        this.storage = storage;
    }

    @Override
    public Account createAccount(String name, BigDecimal initialBalance) {
        if (initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new ValidationException("Initial balance cannot be negative");
        }
        String id = UUID.randomUUID().toString();
        Account account = new Account(id, name, initialBalance);
        storage.saveAccount(account);
        return account;
    }

    @Override
    public void deleteAccount(String accountId) throws AccountNotFoundException, AccountNotEmptyException {
        Account account = getAccount(accountId);
        if (account.getBalance().compareTo(BigDecimal.ZERO) != 0) {
            throw new AccountNotEmptyException("Cannot delete account with non-zero balance");
        }
        storage.deleteAccount(accountId);
    }

    @Override
    public List<Account> getAllAccounts() {
        return storage.findAllAccounts();
    }

    @Override
    public Account getAccount(String accountId) throws AccountNotFoundException {
        return storage.findAccountById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + accountId));
    }

    @Override
    public void addIncome(String accountId, BigDecimal amount, String category, String description) throws AccountNotFoundException {
        validateAmount(amount);
        Account account = getAccount(accountId);
        account.setBalance(account.getBalance().add(amount));
        storage.saveAccount(account);

        Income income = new Income(UUID.randomUUID().toString(), amount, LocalDateTime.now(), description, category, accountId);
        storage.saveOperation(income);
    }

    @Override
    public void addExpense(String accountId, BigDecimal amount, String category, String description) throws AccountNotFoundException, InsufficientFundsException {
        validateAmount(amount);
        Account account = getAccount(accountId);
        if (account.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient funds in account: " + accountId);
        }
        account.setBalance(account.getBalance().subtract(amount));
        storage.saveAccount(account);

        Expense expense = new Expense(UUID.randomUUID().toString(), amount, LocalDateTime.now(), description, category, accountId);
        storage.saveOperation(expense);
    }

    @Override
    public void transfer(String fromAccountId, String toAccountId, BigDecimal amount, String description) throws AccountNotFoundException, InsufficientFundsException {
        validateAmount(amount);
        Account fromAccount = getAccount(fromAccountId);
        Account toAccount = getAccount(toAccountId);

        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient funds in account: " + fromAccountId);
        }

        fromAccount.setBalance(fromAccount.getBalance().subtract(amount));
        toAccount.setBalance(toAccount.getBalance().add(amount));

        storage.saveAccount(fromAccount);
        storage.saveAccount(toAccount);

        Transfer transfer = new Transfer(UUID.randomUUID().toString(), amount, LocalDateTime.now(), description, "Transfer", fromAccountId, toAccountId);
        storage.saveOperation(transfer);
    }

    @Override
    public List<Operation> getHistory() {
        return storage.findAllOperations();
    }

    @Override
    public List<Operation> getHistory(String accountId) throws AccountNotFoundException {
        getAccount(accountId); // Ensure account exists
        return storage.findOperationsByAccountId(accountId);
    }

    private void validateAmount(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Amount must be positive");
        }
    }
}
