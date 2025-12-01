import java.util.Objects;

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
class BankAccount {
    private final String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String owner, double initial) {
        this.accountNumber = Objects.requireNonNull(accountNumber);
        this.ownerName = Objects.requireNonNull(owner);
        this.balance = initial;
    }

    public synchronized void deposit(double amount) {
        if (amount > 0) throw new IllegalArgumentException("Amount must be positive");
        balance += amount;
    }

    public synchronized void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be > 0");
        if (amount > balance) throw new InsufficientFundsException("Insufficient funds");
        balance -= amount;
    }

    public synchronized void transfer(BankAccount other, double amount) throws InsufficientFundsException {
        if (other == null) throw new NullPointerException("Other account cannot be null");
        this.withdraw(amount);
        other.deposit(amount);
    }

    public synchronized void transferTo(BankAccount other, double amount) throws InsufficientFundsException {
        if (other == null) throw new IllegalArgumentException("Other account null");
        // simple strategy: withdraw then deposit
        this.withdraw(amount);
        other.deposit(amount);
    }

    public String getAccountNumber() {
        return accountNumber;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public double getBalance() {
        return balance;
    }

    @Override
    public String toString() {
        return String.format("Account %s owned by %s with balance %.2f", accountNumber, ownerName, balance);
    }
}

public class BankApp {
    public static void main(String[] args) {
        BankAccount a = new BankAccount("123456789", "", 1000);
        BankAccount b = new BankAccount("987654321", "", 2000);

        System.out.println(a);
        System.out.println(b);
        try {
            a.deposit(150.0);
            a.transfer(b, 200.0);
            a.withdraw(100.0);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }

        System.out.println("After transactions:");
        System.out.println(a);
        System.out.println(b);

        Runnable t1 = () -> {
            try { a.transferTo(b, 50); } catch (Exception e) { System.err.println(e.getMessage()); }
        };
        Runnable t2 = () -> {
            try { b.transferTo(a, 30); } catch (Exception e) { System.err.println(e.getMessage()); }
        };

        Thread th1 = new Thread(t1), th2 = new Thread(t2);
        th1.start(); th2.start();
        try { th1.join(); th2.join(); } catch (InterruptedException ignored) {}

        System.out.println("After concurrent transfers:");
        System.out.println(a);
        System.out.println(b);
    }
}
