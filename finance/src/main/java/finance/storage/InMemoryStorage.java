package finance.storage;

import finance.model.Account;
import finance.model.Expense;
import finance.model.Income;
import finance.model.Operation;
import finance.model.Transfer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class InMemoryStorage implements Storage {
    private final Map<String, Account> accounts = new HashMap<>();
    private final List<Operation> operations = new ArrayList<>();

    @Override
    public void saveAccount(Account account) {
        accounts.put(account.getId(), account);
    }

    @Override
    public Optional<Account> findAccountById(String id) {
        return Optional.ofNullable(accounts.get(id));
    }

    @Override
    public List<Account> findAllAccounts() {
        return new ArrayList<>(accounts.values());
    }

    @Override
    public void deleteAccount(String id) {
        accounts.remove(id);
    }

    @Override
    public void saveOperation(Operation operation) {
        operations.add(operation);
    }

    @Override
    public List<Operation> findAllOperations() {
        return new ArrayList<>(operations);
    }

    @Override
    public List<Operation> findOperationsByAccountId(String accountId) {
        return operations.stream()
                .filter(op -> {
                    if (op instanceof Income) {
                        return ((Income) op).getAccountId().equals(accountId);
                    } else if (op instanceof Expense) {
                        return ((Expense) op).getAccountId().equals(accountId);
                    } else if (op instanceof Transfer) {
                        Transfer t = (Transfer) op;
                        return t.getFromAccountId().equals(accountId) || t.getToAccountId().equals(accountId);
                    }
                    return false;
                })
                .collect(Collectors.toList());
    }
}
