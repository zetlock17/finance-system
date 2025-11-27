package finance.storage;

import finance.model.Account;
import finance.model.Operation;
import java.util.List;
import java.util.Optional;

public interface Storage {
    void saveAccount(Account account);
    Optional<Account> findAccountById(String id);
    List<Account> findAllAccounts();
    void deleteAccount(String id);

    void saveOperation(Operation operation);
    List<Operation> findAllOperations();
    List<Operation> findOperationsByAccountId(String accountId);
}
