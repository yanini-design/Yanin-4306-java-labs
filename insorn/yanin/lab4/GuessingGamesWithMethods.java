package insorn.yanin.lab4;

import java.util.Scanner;

/**
 * GuessingGamesWithMethods is a number guessing game that is divided into
 * methods. The user chooses the min value, the max value, and the maximum
 * number of tries once, and then plays games until the user wants to stop.
 *
 * @author Yanin Insorn
 * @version 1.0
 */
public class GuessingGamesWithMethods {
    static int min;
    static int max;
    static int maxTries;
    static Scanner input = new Scanner(System.in);
    static int answer;
    static int numTries;

    /**
     * Starts the program by configuring the game and then playing the games.
     *
     * @param args the program arguments; one integer can be given to set
     *             the answer
     */
    public static void main(String[] args) {
        configure();
        playGames(args);
    }

    /**
     * Reads the min value, the max value, and the maximum number of tries
     * from the user. It asks again if the max value is less than the min
     * value, or if the maximum number of tries is less than 1.
     */
    public static void configure() {
        System.out.print("Enter the min value:");
        min = input.nextInt();

        System.out.print("Enter the max value:");
        max = input.nextInt();
        while (max < min) {
            System.out.println("The max value must be at least equal to the min value");
            System.out.print("Enter the max value:");
            max = input.nextInt();
        }
        System.out.print("Enter the maximum number of tries:");
        maxTries = input.nextInt();
        while (maxTries < 1) {
            System.out.println("The maximum number of tries must be greater than 0");
            System.out.print("Enter the maximum value:");
            maxTries = input.nextInt();
        }
    }

    /**
     * Generates the answer for a game. If there is exactly one program
     * argument, it is used as the answer. Otherwise, a random number from
     * the min value to the max value is chosen.
     *
     * @param args the program arguments
     * @return the answer of the game
     */
    public static int genAnswer(String[] args) {
        if (args.length == 1) {
            answer = Integer.parseInt(args[0]);
        } else {
            answer = min + (int) (Math.random() * (max - min + 1));
        }
        return answer;
    }

    /**
     * Reads a guess from the user. It asks again until the number is between
     * the min value and the max value.
     *
     * @return the number that the user guessed
     */
    public static int readGuess() {
        int guess;
        do {
            System.out.print("Enter an integer between " + min + " and " + max + ":");
            guess = input.nextInt();
            if (guess < min || guess > max) {
                System.out.println("The number must be between " + min + " and " + max);
            }
        } while (guess < min || guess > max);
        return guess;
    }

    /**
     * Compares the guess with the answer and prints a message that says
     * whether the guess is correct, too high, or too low.
     *
     * @param guess  the number that the user guessed
     * @param answer the answer of the game
     * @return true if the guess is correct, false otherwise
     */
    public static boolean checkGuess(int guess, int answer) {
        if (guess == answer) {
            System.out.println("Congratulations!");
            return true;
        } else if (guess > answer) {
            System.out.println("Try a lower number!");
            return false;
        } else {
            System.out.println("Try a higher number!");
            return false;
        }
    }

    /**
     * Prints the result of a game. If the user guessed correctly, it prints
     * the number of tries. Otherwise, it says that the user ran out of guesses
     * and shows the answer.
     *
     * @param correct  true if the user guessed the answer
     * @param numTries the number of tries that the user used
     * @param answer   the answer of the game
     */
    public static void printResult(boolean correct, int numTries, int answer) {
        if (correct == true) {
            if (numTries == 1) {
                System.out.println("You have tried " + numTries + " time.");
                return;
            } else {
                System.out.println("You have tried " + numTries + " times.");
                return;
            }
        }

        if (numTries <= maxTries) {
            System.out.println(
                    "You have tried " + maxTries + (maxTries == 1 ? " time." : " times.") + " You ran out of guesses");
            System.out.println("The answer is " + answer);
        }
    }

    static boolean correct;

    /**
     * Plays one game. The user keeps guessing until the guess is correct or
     * the maximum number of tries is reached, and then the result is printed.
     *
     * @param answer the answer of the game
     */
    public static void playGame(int answer) {
        System.out.println("Welcome to a number guessing game!");
        int numTries = 0;
        boolean correct = false;

        do {
            int guess = readGuess();
            numTries++;
            correct = checkGuess(guess, answer);
        } while (!correct && numTries < maxTries);

        printResult(correct, numTries, answer);
    }

    /**
     * Asks the user whether to play another game.
     *
     * @return true if the user enters y or Y, false otherwise
     */
    public static boolean playAgain() {
        System.out.print("Want to play again (Y or y):");
        String reply = input.next();
        return reply.equals("y") || reply.equals("Y");
    }

    /**
     * Plays games repeatedly until the user does not want to play again, and
     * then prints a goodbye message.
     *
     * @param args the program arguments that are used to generate the answer
     */
    public static void playGames(String[] args) {
        do {
            int answer = genAnswer(args);
            playGame(answer);
        } while (playAgain());
        System.out.println("Thank you for playing our games. Bye!");
    }
}
