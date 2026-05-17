import java.util.Scanner;

public class ATMSimulator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int balance = 5000;
        int pin = 1234;

        System.out.println("===== Welcome to ATM Simulator =====");

        System.out.print("Enter ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == pin) {

            int choice;

            do {
                System.out.println("\n----- ATM MENU -----");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        System.out.println("Current Balance: Rs." + balance);
                        break;

                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        int deposit = sc.nextInt();
                        balance += deposit;
                        System.out.println("Amount Deposited Successfully!");
                        System.out.println("Updated Balance: Rs." + balance);
                        break;

                    case 3:
                        System.out.print("Enter amount to withdraw: ");
                        int withdraw = sc.nextInt();

                        if (withdraw <= balance) {
                            balance -= withdraw;
                            System.out.println("Please collect your cash.");
                            System.out.println("Remaining Balance: Rs." + balance);
                        } else {
                            System.out.println("Insufficient Balance!");
                        }
                        break;

                    case 4:
                        System.out.println("Thank You for Using ATM!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 4);

        } else {
            System.out.println("Incorrect PIN!");
        }

        sc.close();
    }
}
