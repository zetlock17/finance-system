package finance.model;

import java.math.BigDecimal;

public class Account {
    private String id;
    private String name;
    private BigDecimal balance;

    public Account(String id, String name, BigDecimal balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{id='" + id + "', name='" + name + "', balance=" + balance + "}";
    }
}
