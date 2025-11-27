package finance.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public abstract class Operation {
    private String id;
    private BigDecimal amount;
    private LocalDateTime dateTime;
    private String description;
    private String category;

    public Operation(String id, BigDecimal amount, LocalDateTime dateTime, String description, String category) {
        this.id = id;
        this.amount = amount;
        this.dateTime = dateTime;
        this.description = description;
        this.category = category;
    }

    public String getId() {
        return id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String toString() {
        return "Operation{id='" + id + "', amount=" + amount + ", dateTime=" + dateTime + ", description='" + description + "', category='" + category + "'}";
    }
}
