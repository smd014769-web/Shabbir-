import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BankAccount {
    private final String accountNumber;
    private final String accountHolder;
    private double balance;
    private final List<String> transactions;

    public BankAccount(String accountNumber, String accountHolder, double openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = openingBalance;
        this.transactions = new ArrayList<>();
        transactions.add(String.format("Account opened with balance: Rs. %.2f", openingBalance));
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactions.add(String.format("Deposited: Rs. %.2f | Balance: Rs. %.2f", amount, balance));
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            return false;
        }
        balance -= amount;
        transactions.add(String.format("Withdrawn: Rs. %.2f | Balance: Rs. %.2f", amount, balance));
        return true;
    }

    public List<String> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }
}
