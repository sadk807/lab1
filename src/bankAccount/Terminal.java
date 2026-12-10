package bankAccount;
import java.util.Scanner;

public class Terminal {
    Scanner sc = new Scanner(System.in);
    private double lastTransfer = 0;

    public boolean login(CustomerAccount account) {
        System.out.println("Welcome to your bank!");
        int attempt = 0;
        while (attempt < 3) {
            System.out.println("Enter your login and password:");
            String enterLogin = sc.nextLine();
            String enterPassword = sc.nextLine();
            if (enterLogin.equals(account.login) && enterPassword.equals(account.password)) {
                return true;
            } else {
                attempt++;
                System.out.println("Wrong login or password, please try again. "+"Attempts left:"+(attempt-3));
            }
        }
        System.out.println("ALERT! Someone is trying to log in your account!");
        return false;
    }


    public void Menu(CustomerAccount account){
        int choice= 0;
        while (choice!=7) {
            System.out.println("\n1 - to show current balance");
            System.out.println("2 - to withdraw money");
            System.out.println("3 - to deposit money");
            System.out.println("4 - to quit");
            System.out.println("5 - to transfer");
            System.out.println("6 - to return");

            choice= sc.nextInt();

            switch (choice) {
                case 1 -> CurrentBalance(account);
                case 2 -> WithdrawMoney(account);
                case 3 -> DepositMoney(account);
                case 4 -> toQuit(account);
                case 5 -> transfer(account);
                case 6 -> Return(account);
                default -> System.out.println("Invalid operation");
            }
        }
    }

    private void Return(CustomerAccount account) {
       if (lastTransfer>0){
           account.balance+=lastTransfer;
           System.out.println("Returned "+ lastTransfer + " from "+ account.receiver);
           System.out.println("Your current balance is " + account.balance);
       }
    }

    private void transfer(CustomerAccount account) {
        System.out.println("How much do you wanna transfer?");
        double amount= sc.nextDouble();
        sc.nextLine();
        System.out.println("Transfer to whom? ");
        String receiver = sc.nextLine();
        if (receiver.equals(account.receiver) && amount<= account.balance){
            account.balance-=amount;
            lastTransfer=amount;
            System.out.println("Your current balance is "+ account.balance);
        } else {
            System.out.println("Invalid");
        }
    }

    private void toQuit(CustomerAccount account) {
        System.out.println("End of operation");
        System.exit(0);
    }

    private void DepositMoney(CustomerAccount account) {
        System.out.println("How many do you want to put?");
        double amount = sc.nextDouble();
        if (amount<=0){
            System.out.println("Invalid");
            return;
        }
        if (amount>account.balance){
            account.balance+=amount;
            System.out.println("Your current balance is "+account.balance);
        }
    }

    private void WithdrawMoney(CustomerAccount account) {
        System.out.println("How many do you want to withdraw?");
        int amount = sc.nextInt();
        if (amount<=0 && amount>account.balance){
            System.out.println("Invalid");
            return;
        }
        if (amount<= account.balance){
            account.balance -=amount;
            System.out.println("Your current balance is "+ account.balance);
        }
    }

    private void CurrentBalance(CustomerAccount account) {
        System.out.println("Your current balance is "+ account.balance);
    }
}

