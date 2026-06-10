import java.util.Scanner;

class BankAccount {

    private String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double balance) {
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public void deposit(double amount) {

        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
            System.out.println("New Balance: R" + balance);
        }
        else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        }
        else if (amount > balance) {
            System.out.println("Insufficient funds!");
        }
        else {
            balance -= amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining Balance: R" + balance);
        }
    }
    public void checkBalance() {
        System.out.println("Current Balance: R" + balance);
    }

    public String getAccountHolder() {
        return accountHolder;
    }
}

class ATM {

    private BankAccount account;
    public ATM(BankAccount account) {
        this.account = account;
    }
    public void showMenu() {

        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("          ATM MENU");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                    account.checkBalance();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: R");
                    double depositAmount = input.nextDouble();
                    account.deposit(depositAmount);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: R");
                    double withdrawAmount = input.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM!");
                    break;

                default:
                    System.out.println("Invalid option! Try again.");
            }

        } while (choice != 4);

        input.close();
    }
}

// Main Class
public class ATMSystem{

    public static void main(String[] args) {

        // Create Bank Account
        BankAccount userAccount = new BankAccount("Chulani Ndumndum", 5000);

        // Create ATM
        ATM atm = new ATM(userAccount);

        // Start ATM
        System.out.println("Welcome, " + userAccount.getAccountHolder() + "!");
        atm.showMenu();
    }
} 
    

