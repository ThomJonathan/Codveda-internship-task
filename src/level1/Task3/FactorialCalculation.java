package level1.Task3;

import java.util.InputMismatchException;
import java.util.Scanner;

public class FactorialCalculation {
    //start of factorial calculation
    public void startFactorialCalculation() {
        Scanner userInput = new Scanner(System.in);
        System.out.println("Welcome to the Factorial Calculation Program!");
        int number;
        while (true) {
            System.out.print("Enter a non-negative integer to calculate its factorial: ");
            if (userInput.hasNextInt()) {
                number = userInput.nextInt();
                if (number < 0) {
                    System.out.println("Invalid input. Negative numbers are not allowed. Please enter 0 or a positive integer.");
                    continue;
                }
                break;
            } else {
                System.out.println("Invalid input. Please enter an integer value.");
                userInput.next();
            }
        }
        long factorialNumber = factorial(number);
        System.out.println("\n Factorial of " + number + " is: " + factorialNumber);

        int option;
        while (true) {
            System.out.println("\n Do you want to calculate another factorial? (1 for Yes / 2 for No): ");
            try {
                option = userInput.nextInt();
                if (option == 1) {
                    startFactorialCalculation();
                    break;
                } else if (option == 2) {
                    System.out.println("Exiting the program. Goodbye!");
                    break;
                } else {
                    System.out.println("Invalid option. Please enter 1 or 2.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter 1 or 2.");
                userInput.next();
            }
        }
    }


    // Method to calculate factorial using recursion
    public static long factorial(int number) {
        if (number == 0 || number == 1) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    public static void main(String[] args) {
        FactorialCalculation fc = new FactorialCalculation();
        fc.startFactorialCalculation();
    }
}
