import java.util.ArrayList;

public class Account {
    private String accountHolder;
    private double balance;

    private ArrayList<Double> transactionHistory = new ArrayList<>();

    public Account(String accountHolder,double balance){
        this.accountHolder=accountHolder;
        this.balance=balance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount){
        if(amount<=0){
            throw new IllegalArgumentException("Amount must be positive");
        }
        balance+=amount;
        addTransaction(amount);
        System.out.println("Deposited: "+amount);
    }

    public void processTransaction(double amount) throws InsufficientFundException{
        if(amount<0){
            throw new IllegalArgumentException("Account cannot be negative");
        }

        if(amount>balance){
            throw new InsufficientFundException("Insufficient Balance");
        }
        balance-=amount;
        addTransaction(-amount);

        System.out.println("withdrawal successful: "+amount);
    }

    public void addTransaction(double amount){
        if(transactionHistory.size()==5){
            transactionHistory.remove(0);
        }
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
