package finance.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Income extends Operation {
    private String accountId;

    public Income(String id, BigDecimal amount, LocalDateTime dateTime, String description, String category, String accountId) {
        super(id, amount, dateTime, description, category);
        this.accountId = accountId;
    }

    public String getAccountId() {
        return accountId;
    }

    @Override
    public String toString() {
        return "Income{" + super.toString() + ", accountId='" + accountId + "'}";
    }
}
