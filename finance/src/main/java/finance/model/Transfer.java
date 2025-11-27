package finance.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transfer extends Operation {
    private String fromAccountId;
    private String toAccountId;

    public Transfer(String id, BigDecimal amount, LocalDateTime dateTime, String description, String category, String fromAccountId, String toAccountId) {
        super(id, amount, dateTime, description, category);
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
    }

    public String getFromAccountId() {
        return fromAccountId;
    }

    public String getToAccountId() {
        return toAccountId;
    }

    @Override
    public String toString() {
        return "Transfer{" + super.toString() + ", fromAccountId='" + fromAccountId + "', toAccountId='" + toAccountId + "'}";
    }
}
