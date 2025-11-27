package finance.exception;

public class AccountNotEmptyException extends FinanceException {
    public AccountNotEmptyException(String message) {
        super(message);
    }
}
