package at.ac.hcw.q07_inheritance_vs_encapsulation;

import java.util.List;

/** Question 7: inheritance vs. encapsulation. */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== 1. Encapsulation: the object protects its own state ===");
        BankAccount account = new BankAccount("Anna");
        account.deposit(100);
        System.out.println("  " + account);
        try {
            account.withdraw(500);
        } catch (IllegalStateException e) {
            System.out.println("  withdraw(500) rejected: " + e.getMessage());
        }
        // account.balance = -1000;
        //   -> error: balance has private access in BankAccount
        System.out.println("  " + account + "  (still valid)");

        System.out.println();
        System.out.println("=== 2. Without encapsulation: nothing stops invalid values ===");
        OpenAccount open = new OpenAccount("Ben");
        open.balance = -1000; // compiles and runs, the rule is broken
        System.out.println("  " + open);

        System.out.println();
        System.out.println("=== 3. Inheritance: SavingsAccount reuses and extends BankAccount ===");
        SavingsAccount savings = new SavingsAccount("Clara", 0.05);
        savings.deposit(200);   // inherited
        savings.addInterest();  // new in SavingsAccount
        System.out.println("  " + savings);

        System.out.println();
        System.out.println("=== 4. Both together: the inherited checks also protect the subclass ===");
        try {
            savings.withdraw(1000); // inherited method, inherited validation
        } catch (IllegalStateException e) {
            System.out.println("  savings.withdraw(1000) rejected: " + e.getMessage());
        }
        // And a SavingsAccount can be used wherever a BankAccount is expected
        List<BankAccount> accounts = List.of(account, savings);
        double total = 0;
        for (BankAccount a : accounts) {
            total += a.getBalance();
        }
        System.out.println("  total of all accounts: " + total);
    }
}
