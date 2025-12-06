package level1.Task2;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    // Menu method to display options
    public void menu() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("\n 1. Start Game \n 2. Exit");

        // Loop until user chooses to exit
        while (true) {
            int option;
            // Get user input with validation
            try {
                System.out.print("Please select an option: ");
                option = input.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                input.next();
                continue;
            }
            if (option == 1) {
                startGame();
            } else if (option == 2) {
                System.out.println("Exiting the game. Goodbye!");
                break;
            } else {
                System.out.println("Invalid option. Please try again.");
            }
        }
    }

    // Method to start the number guessing game
    public void startGame() {
        Scanner scanner = new Scanner(System.in);

        // Generate a random number between 1 and 10
        Random randomize = new Random();
        int randomNumber = randomize.nextInt(10) + 1;

        // Allow the user a maximum of 5 trials to guess the number
        int maximumTrials = 5;

        // Loop for each trial
        for (int trial = 1; trial <= maximumTrials; trial++) {
            System.out.println("Trial " + trial + " of " + maximumTrials);
            System.out.println("Guess the number between 1 and 10:");
            int userGuess = 0;

            // Get user guess with validation
            while (true) {
                try {
                    userGuess = scanner.nextInt();
                    if (userGuess < 1 || userGuess > 10) {
                        System.out.println("Please enter a number within the range 1 to 10:");
                        continue;
                    }
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input. Please enter a valid number:");
                    scanner.next();
                }
            }

            if (userGuess == randomNumber) {
                System.out.println("Congratulations! You guessed the correct number: " + randomNumber);
                break;
            } else {
                if (userGuess < randomNumber) {
                    System.out.println("Too low! Try a higher number.\n");
                } else {
                    System.out.println("Too high! Try a lower number.\n");
                }
                if (trial == maximumTrials) {
                    System.out.println("\n Game Over! You've used all your trials. The correct number was: " + randomNumber);
                    break;
                }
            }
        }
        int option;

        // Prompt user to play again or return to main menu
        while (true) {
            System.out.println("\n 1. Play Again \n2. Return to Main Menu");
            try {
                System.out.print("Please select an option: ");
                option = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                continue;
            }
            if (option == 1) {
                startGame();
                return;
            } else if (option == 2) {
                System.out.println("Returning to Main Menu...");
                return;
            }
            System.out.println("Invalid option. Exiting the game. Goodbye!");
            return;
        }

    }

    public static void main(String[] args) {
        NumberGuessingGame game = new NumberGuessingGame();
        game.menu();
    }
}
