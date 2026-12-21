package insorn.yanin.lab5;

import java.util.Scanner;

/**
 * GuessingGame is a number guessing game with its own range, maximum number of
 * tries, and answer.
 *
 * @author Yanin Insorn
 * @version 1.0
 */
public class GuessingGame {
    private int min;
    private int max;
    private int maxTries;
    private int answer;
    private int[] guesses;
    private int numGuesses;
    private static int numGames = 0;
    private static Scanner input = new Scanner(System.in);

    /** Creates a game from 1 to 10 with 3 tries. */
    public GuessingGame() {
        this(1, 10);
    }

    /**
     * Creates a game with 3 tries.
     *
     * @param min the smallest possible answer
     * @param max the largest possible answer
     */
    public GuessingGame(int min, int max) {
        this(min, max, 3);
    }

    /**
     * Creates a game with a random answer.
     *
     * @param min      the smallest possible answer
     * @param max      the largest possible answer
     * @param maxTries the maximum number of tries
     */
    public GuessingGame(int min, int max, int maxTries) {
        this(min, max, maxTries, min + (int) (Math.random() * (max - min + 1)));
    }

    /**
     * Creates a game with a given answer.
     *
     * @param min      the smallest possible answer
     * @param max      the largest possible answer
     * @param maxTries the maximum number of tries
     * @param answer   the number to guess
     */
    public GuessingGame(int min, int max, int maxTries, int answer) {
        this.min = min;
        this.max = max;
        this.maxTries = maxTries;
        this.answer = answer;
        numGames++;
    }

    /**
     * Gets the smallest possible answer.
     *
     * @return the minimum
     */
    public int getMin() {
        return min;
    }

    /**
     * Gets the largest possible answer.
     *
     * @return the maximum
     */
    public int getMax() {
        return max;
    }

    /**
     * Gets the maximum number of tries.
     *
     * @return the maximum number of tries
     */
    public int getMaxTries() {
        return maxTries;
    }

    /**
     * Gets the number of guesses in the last play.
     *
     * @return the number of guesses
     */
    public int getNumGuesses() {
        return numGuesses;
    }

    /**
     * Changes the maximum number of tries if the new value is at least 1.
     *
     * @param maxTries the new maximum number of tries
     */
    public void setMaxTries(int maxTries) {
        if (maxTries >= 1) {
            this.maxTries = maxTries;
        }
    }

    /**
     * Gets the number of games that have been created.
     *
     * @return the number of games
     */
    public static int getNumGames() {
        return numGames;
    }

    /** Plays one game. */
    public void playGame() {
        System.out.println("Welcome to a number guessing game!");
        guesses = new int[maxTries];
        numGuesses = 0;
        boolean correct = false;
        while (!correct && numGuesses < maxTries) {
            int guess = readGuess();
            guesses[numGuesses] = guess;
            numGuesses++;
            correct = checkGuess(guess);
        }
        printResult(correct);
    }

    // Asks until the user types a number in the range.
    private int readGuess() {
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

    // Prints a message about the guess and returns true if it is correct.
    private boolean checkGuess(int guess) {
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

    // Prints the number of tries, and the answer if the user did not win.
    private void printResult(boolean correct) {
        if (correct == true) {
            if (numGuesses == 1) {
                System.out.println("You have tried " + numGuesses + " time.");
                return;
            } else {
                System.out.println("You have tried " + numGuesses + " times.");
                return;
            }
        }
        if (numGuesses <= maxTries) {
            System.out.println(
                    "You have tried " + maxTries + (maxTries == 1 ? " time." : " times.") + " You ran out of guesses");
            System.out.println("The answer is " + answer);
        }
    }

    /**
     * Gets the sum of the guesses in the last play.
     *
     * @return the total of the guesses
     */
    public int guessTotal() {
        return RecursiveArrayOperations.calculateSum(guesses, numGuesses);
    }

    /**
     * Gets the largest guess in the last play.
     *
     * @return the highest guess
     */
    public int guessMax() {
        return RecursiveArrayOperations.findMaximum(guesses, numGuesses);
    }

    /**
     * Describes this game without showing the answer.
     *
     * @return the description
     */
    @Override
    public String toString() {
        return "Guessing game from " + min + " to " + max + " with at most " + maxTries + " tries";
    }
}