import java.util.*;
class Account {
    private String accountHolder;
    private double balance;

    private ArrayList<Double> transactionHistory = new ArrayList<>();

    public Account(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public synchronized double getBalance() {
        return balance;
    }


    public synchronized void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        balance += amount;
        addTransaction(amount);

        System.out.println(Thread.currentThread().getName() + " Deposited: " + amount);
    }

    
    public synchronized void processTransaction(double amount) throws InsufficientFundException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount cannot be negative or zero");
        }

        if (amount > balance) {
            throw new InsufficientFundException("Insufficient Balance");
        }

        balance -= amount;
        addTransaction(-amount);

        System.out.println(Thread.currentThread().getName() + " Withdrawn: " + amount);
    }

    public void addTransaction(double amount) {
        transactionHistory.add(amount);
    }

    public void printMiniStatement() {
        System.out.println("\nLast 5 Transactions:");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        for (double t : transactionHistory) {
            if (t > 0)
                System.out.println("Deposit: " + t);
            else
                System.out.println("Withdraw: " + (-t));
        }
    }
}