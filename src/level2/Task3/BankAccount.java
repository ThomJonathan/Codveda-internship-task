package level2.Task3;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Level 2 - Task 3: Simple Banking Application
 */
public class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative");
        }
        this.balance = initialBalance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        balance -= amount;
    }

    public double getBalance() {
        return balance;
    }

    // Console driver
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Simple Banking Application");

        BankAccount account = new BankAccount(0);
        while (true) {
            System.out.println("\n1. Deposit\n2. Withdraw\n3. Check Balance\n4. Exit");
            System.out.print("Choose an option: ");
            int option;
            try {
                option = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number from 1 to 4.");
                scanner.next();
                continue;
            }

            try {
                switch (option) {
                    case 1:
                        System.out.print("Enter deposit amount: ");
                        double dep = scanner.nextDouble();
                        account.deposit(dep);
                        System.out.println("Deposited successfully. New balance: " + account.getBalance());
                        break;
                    case 2:
                        System.out.print("Enter withdrawal amount: ");
                        double wd = scanner.nextDouble();
                        account.withdraw(wd);
                        System.out.println("Withdrawn successfully. New balance: " + account.getBalance());
                        break;
                    case 3:
                        System.out.println("Current balance: " + account.getBalance());
                        break;
                    case 4:
                        System.out.println("Exiting. Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid option. Please choose 1-4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid amount. Please enter a numeric value.");
                scanner.next();
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
