package at.ac.hcw.q07_inheritance_vs_encapsulation;

/**
 * Encapsulation. The balance is private and can only be changed through
 * deposit() and withdraw(). These methods protect the rule "balance is never negative".
 */
public class BankAccount {

    private final String owner;
    private double balance; // hidden from everyone outside this class, also from subclasses

    public BankAccount(String owner) {
        this.owner = owner;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be positive, was " + amount);
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("amount must be positive, was " + amount);
        }
        if (amount > balance) {
            throw new IllegalStateException("not enough money, balance is " + balance);
        }
        balance -= amount;
    }

    // read access only, there is no setBalance()
    public double getBalance() {
        return balance;
    }

    public String getOwner() {
        return owner;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[" + owner + ", balance " + balance + "]";
    }
}
