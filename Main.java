import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<BankAccount> accounts = new ArrayList<>();

        accounts.add(
                new BankAccount(
                        "1001",
                        "1234",
                        10000
                )
        );

        accounts.add(
                new BankAccount(
                        "1002",
                        "5678",
                        5000
                )
        );

        accounts.add(
                new BankAccount(
                        "1003",
                        "9999",
                        15000
                )
        );

        ATM atm = new ATM(accounts);
        atm.start();
    }
}