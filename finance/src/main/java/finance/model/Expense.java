package finance.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Expense extends Operation {
    private String accountId;

    public Expense(String id, BigDecimal amount, LocalDateTime dateTime, String description, String category, String accountId) {
        super(id, amount, dateTime, description, category);
        this.accountId = accountId;
    }

    public String getAccountId() {
        return accountId;
    }

    @Override
    public String toString() {
        return "Expense{" + super.toString() + ", accountId='" + accountId + "'}";
    }
}
