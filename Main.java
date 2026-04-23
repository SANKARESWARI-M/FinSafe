import java.util.*;

class Main {
    public static void main(String[] arg) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Account Holder name: ");
        String name = sc.nextLine();

        System.out.println("Enter Initial Balance: ");
        double balance = sc.nextDouble();

        Account account = new Account(name, balance);

        while (true) {
            System.out.println("\n--------Finsafe Menu--------");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. View Balance");
            System.out.println("4. Mini Statement");
            System.out.println("5. Exit");
            System.out.println("Choose option:");

            int choice = sc.nextInt();

            
                switch (choice) {

                    case 1:
                        System.out.println("Enter deposit Amount:");
                        double depositAmount = sc.nextDouble();

                        TransactionThread t1 = new TransactionThread(account, depositAmount, 1);
                        t1.start();
                        break;

                    case 2:
                        System.out.println("Enter withdraw amount:");
                        double withdrawAmount = sc.nextDouble();

                        TransactionThread t2 = new TransactionThread(account, withdrawAmount, 2);
                        t2.start();
                        break;

                    case 3:
                        System.out.println("Current Balance: " + account.getBalance());
                        break;

                    case 4:
                        account.printMiniStatement();
                        break;

                    case 5:
                        System.out.println("Exiting... Thank you");
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                }

           
        }
    }
}