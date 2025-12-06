package level1.Task1;

import java.util.Scanner;

public class BasicCalculator {
    // Menu method to display options
    public void menu(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Basic Calculator!");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");
        System.out.println("5. Exit");
        //option validation and handling
        int option;
        while (true){
            System.out.println("Please select an operation:");
            try {
                option = scanner.nextInt();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 5:");
                scanner.next();
            }
        }

        switch (option) {
            case 1:
                System.out.println("You selected Addition.");
                addition();
                break;
            case 2:
                System.out.println("You selected Subtraction.");
                subtraction();
                break;
            case 3:
                System.out.println("You selected Multiplication.");
                multiplication();
                break;
            case 4:
                System.out.println("You selected Division.");
                division();
                break;
            case 5:
                System.out.println("Exiting the calculator. Goodbye!");
                break;
            default:
                System.out.println("Invalid option. Please try again.");
                menu();
                break;
        }
    }

    public void addition() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number:");

        //first number input with validation
        double num1;
        while (true) {
            try {
                num1 = scanner.nextDouble();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid number. Please enter a valid number:");
                scanner.next();
            }
        }

        //second number input with validation
        double num2;
        while (true) {
            System.out.println("Enter second number:");
            try {
                num2 = scanner.nextDouble();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid number. Please enter a valid number:");
                scanner.next();
            }
        }

        double result = num1 + num2;
        System.out.printf("\n" + num1 + " + " + num2 + " = " + result + "\n");

        System.out.println("\nDo you want to perform another operation? \n 1. Yes \n 2. No");

        int choice;

        // Input validation loop for choice
        while (true) {
            try {
                choice = scanner.nextInt();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid choice. Enter 1 for Yes or 2 for No:");
                scanner.next();
            }
        }

        if (choice == 1) {
            System.out.println("Main menu loading...");
            menu();
        } else {
            System.out.println("Exiting the calculator. Goodbye!");
        }
    }

    public void subtraction() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number:");

        //first number input with validation
        double num1;

        // Input validation loop for first number
        while (true) {
            try {
                num1 = scanner.nextDouble();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid number. Please enter a valid number:");
                scanner.next();
            }
        }

        //second number input with validation
        double num2;
        while (true) {
            System.out.println("Enter second number:");
            try {
                num2 = scanner.nextDouble();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid number. Please enter a valid number:");
                scanner.next();
            }
        }

        double result = num1 - num2;
        System.out.printf("\n" + num1 + " - " + num2 + " = " + result + "\n");

        System.out.println("\nDo you want to perform another operation? \n 1. Yes \n 2. No");

        // Input validation loop for choice
        int choice;
        while (true) {
            try {
                choice = scanner.nextInt();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid choice. Enter 1 for Yes or 2 for No:");
                scanner.next();
            }
        }

        if (choice == 1) {
            System.out.println("Main menu loading...");
            menu();
        } else {
            System.out.println("Exiting the calculator. Goodbye!");
        }
    }

    public void multiplication() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter first number:");
        double num1;
        while (true) {
            try {
                num1 = scanner.nextDouble();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid number. Please enter a valid number:");
                scanner.next();
            }
        }

        double num2;
        while (true) {
            System.out.println("Enter second number:");
            try {
                num2 = scanner.nextDouble();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid number. Please enter a valid number:");
                scanner.next();
            }
        }

        double result = num1 * num2;
        System.out.printf("\n" + num1 + " * " + num2 + " = " + result + "\n");

        System.out.println("\nDo you want to perform another operation? \n 1. Yes \n 2. No");
        int choice;
        while (true) {
            try {
                choice = scanner.nextInt();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid choice. Enter 1 for Yes or 2 for No:");
                scanner.next();
            }
        }

        if (choice == 1) {
            System.out.println("Main menu loading...");
            menu();
        } else {
            System.out.println("Exiting the calculator. Goodbye!");
        }
    }

    public void division() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter numerator:");
        double num1;
        while (true) {
            try {
                num1 = scanner.nextDouble();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid number. Please enter a valid number:");
                scanner.next();
            }
        }

        double num2;
        while (true) {
            System.out.println("Enter denominator (non-zero):");
            try {
                num2 = scanner.nextDouble();
                if (num2 == 0) {
                    System.out.println("Error: Division by zero is not allowed. Please re-enter a non-zero denominator.");
                    continue;
                }
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid number. Please enter a valid number:");
                scanner.next();
            }
        }

        double result = num1 / num2;
        System.out.printf("\n" + num1 + " / " + num2 + " = " + result + "\n");

        System.out.println("\nDo you want to perform another operation? \n 1. Yes \n 2. No");
        int choice;
        while (true) {
            try {
                choice = scanner.nextInt();
                break;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid choice. Enter 1 for Yes or 2 for No:");
                scanner.next();
            }
        }

        if (choice == 1) {
            System.out.println("Main menu loading...");
            menu();
        } else {
            System.out.println("Exiting the calculator. Goodbye!");
        }
    }

    public static void main(String[] args) {
        BasicCalculator calculator = new BasicCalculator();
        calculator.menu();
    }
}
