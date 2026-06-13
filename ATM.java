import java.util.ArrayList;
import java.util.Scanner;

public class ATM {

    private ArrayList<BankAccount> accounts;
    private Scanner sc;

    public ATM(ArrayList<BankAccount> accounts) {
        this.accounts = accounts;
        this.sc = new Scanner(System.in);
    }

    public void start() {

        BankAccount currentAccount = login();

        if (currentAccount == null) {
            System.out.println("Authentication failed.");
            return;
        }

        int choice;

        do {

            displayMenu();
            choice = getValidChoice();

            switch (choice) {

                case 1:
                    currentAccount.deposit(getValidAmount());
                    break;

                case 2:
                    currentAccount.withdraw(getValidAmount());
                    break;

                case 3:
                    System.out.printf(
                            "Current Balance: Rs %.2f%n",
                            currentAccount.getBalance()
                    );
                    break;

                case 4:
                    System.out.println("Thank you for using the ATM.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 4);
    }

    private BankAccount login() {

        System.out.println("===== ATM LOGIN =====");

        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        for (BankAccount account : accounts) {

            if (account.getAccountNumber().equals(accountNumber)
                    && account.validatePin(pin)) {

                System.out.println("Login Successful!");
                return account;
            }
        }

        return null;
    }

    private void displayMenu() {

        System.out.println("\n===== ATM MENU =====");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    private int getValidChoice() {

        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }

        return sc.nextInt();
    }

    private double getValidAmount() {

        double amount;

        while (true) {

            System.out.print("Enter amount: ");

            while (!sc.hasNextDouble()) {
                System.out.print("Enter a valid amount: ");
                sc.next();
            }

            amount = sc.nextDouble();

            if (amount <= 0) {
                System.out.println("Amount must be greater than zero.");
            } else {
                return amount;
            }
        }
    }
}