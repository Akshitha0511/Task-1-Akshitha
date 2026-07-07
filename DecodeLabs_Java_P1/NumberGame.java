import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int score = 0;
        char choice;

        System.out.println("===== NUMBER GUESSING GAME =====");

        do {
            int numberToGuess = rand.nextInt(100) + 1; // 1 to 100
            int userGuess = -1;
            int tries = 0;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("Try to guess it!");

            while (userGuess != numberToGuess) {
                try {
                    System.out.print("Enter your guess: ");
                    userGuess = scanner.nextInt();
                    tries++;

                    if (userGuess > numberToGuess) {
                        System.out.println("Too High!");
                    } else if (userGuess < numberToGuess) {
                        System.out.println("Too Low!");
                    } else {
                        System.out.println("\nCorrect!");
                        System.out.println("You guessed the number in " + tries + " attempts.");
                        int roundPoints = Math.max(100 - (tries - 1) * 10, 10);
                        score += roundPoints;
                        System.out.println("Round Score: " + roundPoints);
                        System.out.println("Total Score: " + score);
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please enter an integer.");
                    scanner.nextLine(); // clear buffer
                }
            }

            System.out.print("\nPlay Again? (Y/N): ");
            choice = scanner.next().charAt(0);

        } while (Character.toUpperCase(choice) == 'Y');

        System.out.println("\n===== GAME OVER =====");
        System.out.println("Final Score: " + score);
        System.out.println("I Hope You enjoyed this game");
        System.out.println("Thank you for playing!");
        scanner.close();
    }
}