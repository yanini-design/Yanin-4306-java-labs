package insorn.yanin.lab4;

import java.util.Scanner;

/**
 * NumberGuessingMethodGame is a number guessing game that is divided into
 * methods. The program picks an answer from 1 to 20 (or uses the program
 * argument as the answer), and the user has up to 5 tries to guess it.
 *
 * @author Yanin Insorn
 * @version 1.0
 */
public class NumberGuessingMethodGame {
    static final int MIN = 1;
    static final int MAX = 20;
    static final int MAX_TRIES = 5;
    static Scanner input = new Scanner(System.in);
    static int answer;
    static int tries = 1;
    static int guess;

    /**
     * Generates the answer for the game. If there is exactly one program
     * argument, it is used as the answer. Otherwise, a random number from
     * MIN to MAX is chosen.
     *
     * @param args the program arguments
     * @return the answer of the game
     */
    public static int genAnswer(String[] args) {
        if (args.length == 1) {
            answer = Integer.parseInt(args[0]);
        } else {
            answer = MIN + (int) (Math.random() * (MAX - MIN + 1));
        }
        return answer;
    }

    /**
     * Asks the user to enter a number and reads it from the keyboard.
     *
     * @return the number that the user guessed
     */
    public static int readGuess() {
        System.out.print("Enter an integer between 1 and 20:");
        int guess = input.nextInt();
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
     * Prints the result of the game. If the user guessed correctly, it prints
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
                System.out.print("You have tried " + numTries + " time.");
                return;
            } else {
                System.out.print("You have tried " + numTries + " times.");
                return;
            }
        }

        if (numTries <= MAX_TRIES) {
            System.out.println("You have tried 5 times. You ran out of guesses");
            System.out.println("The answer is " + answer);
        }
    }

    static boolean correct;

    /**
     * Plays one round of the game. The user keeps guessing until the guess is
     * correct or the number of tries reaches MAX_TRIES, and then the result
     * is printed.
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
        } while (!correct && numTries < MAX_TRIES);

        printResult(correct, numTries, answer);
    }

    /**
     * Starts the program by generating the answer and playing the game.
     *
     * @param args the program arguments; one integer can be given to set
     *             the answer
     */
    public static void main(String[] args) {
        int answer = genAnswer(args);
        playGame(answer);
    }

}
