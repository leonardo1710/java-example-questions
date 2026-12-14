package at.ac.hcw.q07_inheritance_vs_encapsulation;

/**
 * Inheritance. A SavingsAccount "is a" BankAccount. It reuses deposit(), withdraw()
 * and getBalance() and adds interest on top.
 */
public class SavingsAccount extends BankAccount {

    private final double interestRate;

    public SavingsAccount(String owner, double interestRate) {
        super(owner);
        this.interestRate = interestRate;
    }

    public void addInterest() {
        double interest = getBalance() * interestRate;
        // The subclass also has to respect the encapsulation of BankAccount:
        // balance += interest;
        //   -> error: balance has private access in BankAccount
        deposit(interest); // so it uses the public method, including its checks
    }
}
