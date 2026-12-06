package oops;

import java.math.BigDecimal;

class Wallet {
    private final String owner;
    private BigDecimal balance;

    public Wallet(String owner, BigDecimal initialBalance) {
        if (owner == null || owner.isBlank()) {
            throw new IllegalArgumentException("Owner cannot be blank");
        }
        if (initialBalance == null || initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.owner = owner;
        this.balance = initialBalance;
    }

    public void deposit(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        // BigDecimal is immutable: .add() returns a NEW object, so reassign it!
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount){
        if(amount==null||amount.compareTo(BigDecimal.ZERO)<=0){

            throw new IllegalArgumentException("Withdrawal must be positive");
        }if(amount.compareTo(this.balance)>0){
            throw new IllegalStateException("Insufficient funds");
        }
        this.balance = this.balance.subtract(amount);

    }
    public BigDecimal getBalance() {
        return this.balance;
    }
}

