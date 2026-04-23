public class TransactionThread extends Thread {
    private Account account;
    private double amount;
    private int type; 

    public TransactionThread(Account account, double amount, int type) {
        this.account = account;
        this.amount = amount;
        this.type = type;
    }

    public void run() {
    try {
        if (type == 1) {
            account.deposit(amount);
        } else if (type == 2) {
            account.processTransaction(amount);
        }
    } 
    catch (InsufficientFundException e) {
        System.out.println(Thread.currentThread().getName() + 
            " Insufficient Funds: " + e.getMessage());
    } 
    catch (IllegalArgumentException e) {
        System.out.println(Thread.currentThread().getName() + 
            " Invalid Input: " + e.getMessage());
    } 
    catch (Exception e) {
        System.out.println(Thread.currentThread().getName() + 
            " Error: " + e.getMessage());
    }
}
} 