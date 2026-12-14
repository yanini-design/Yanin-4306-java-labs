package insorn.yanin.lab4;

import java.util.Scanner;
import java.util.Arrays;

/**
 * GuessingGamesWithHistory is a number guessing game that keeps the guesses
 * of each game in an array. It rejects a guess that the user already made,
 * prints the guesses from the lowest to the highest at the end of each game,
 * and lets the user review the guesses of the game.
 *
 * @author Yanin Insorn
 * @version 1.0
 */
public class GuessingGamesWithHistory {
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
     * Checks whether a number is already among the guesses made so far.
     *
     * @param guesses    the array that keeps the guesses
     * @param numGuesses the number of guesses stored in the array
     * @param guess      the number to look for
     * @return true if the number was already guessed, false otherwise
     */
    public static boolean hasGuessed(int[] guesses, int numGuesses, int guess) {
        for (int i = 0; i < numGuesses; i++) {
            if (guesses[i] == guess) {
                return true;
            }
        }
        return false;
    }

    /**
     * Makes a copy of an array and sorts the copy from the lowest to the
     * highest value. The original array is not changed.
     *
     * @param values the array of values to sort
     * @return a new array with the values in ascending order
     */
    public static int[] sortAscending(int[] values) {
        int[] sorted = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            sorted[i] = values[i];
        }
        for (int i = 0; i < sorted.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < sorted.length; j++) {
                if (sorted[j] < sorted[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = sorted[i];
            sorted[i] = sorted[minIndex];
            sorted[minIndex] = temp;
        }
        return sorted;
    }

    /**
     * Plays one game. The user keeps guessing until the guess is correct or
     * the maximum number of tries is reached. A repeated guess is rejected and
     * does not count as a try. At the end, the result and the sorted guesses
     * are printed.
     *
     * @param answer the answer of the game
     * @return the guesses of the game in the order that they were made
     */
    public static int[] playGame(int answer) {
        System.out.println("Welcome to a number guessing game!");
        int[] guesses = new int[maxTries];
        int numTries = 0;
        boolean correct = false;

        while (!correct && numTries < maxTries) {
            int guess = readGuess();
            if (hasGuessed(guesses, numTries, guess)) {
                System.out.println("You already guessed " + guess + ". Try another number.");
            } else {
                guesses[numTries] = guess;
                numTries++;
                correct = checkGuess(guess, answer);
            }
        }
        printResult(correct, numTries, answer);

        int[] made = new int[numTries];
        for (int i = 0; i < numTries; i++) {
            made[i] = guesses[i];
        }
        System.out.println("Your guesses from lowest to highest: " + Arrays.toString(sortAscending(made)));
        return made;
    }

    /**
     * Prints all of the guesses with their guess numbers.
     *
     * @param guesses the guesses of the game
     */
    public static void displayGuesses(int[] guesses) {
        for (int i = 0; i < guesses.length; i++) {
            System.out.println("Guess " + (i + 1) + ": " + guesses[i]);
        }
    }

    /**
     * Asks the user for a guess number and prints that guess. It prints an
     * error message if the guess number is out of range.
     *
     * @param guesses the guesses of the game
     */
    public static void lookUpGuess(int[] guesses) {
        System.out.print("Enter a guess number to see it (1-" + guesses.length + "):");
        int number = input.nextInt();
        if (number >= 1 && number <= guesses.length) {
            System.out.println("Guess " + number + ": " + guesses[number - 1]);
        } else {
            System.out.println("The guess number must be between 1 and " + guesses.length);
        }
    }

    /**
     * Lets the user review the guesses of a game. The user can enter a to see
     * all guesses or g to see one guess. Any other input ends the review.
     *
     * @param guesses the guesses of the game
     */
    public static void reviewGuesses(int[] guesses) {
        boolean reviewing = true;
        while (reviewing) {
            System.out.print("Review your guesses (a = all, g = one guess, other key = done):");
            String reply = input.next();
            if (reply.equals("a")) {
                displayGuesses(guesses);
            } else if (reply.equals("g")) {
                lookUpGuess(guesses);
            } else {
                reviewing = false;
            }
        }
    }

    /**
     * Plays games repeatedly until the user does not want to play again. The
     * user can review the guesses after each game, and a goodbye message is
     * printed at the end.
     *
     * @param args the program arguments that are used to generate the answer
     */
    public static void playGames(String[] args) {
        boolean again;
        do {
            int answer = genAnswer(args);
            int[] guesses = playGame(answer);
            reviewGuesses(guesses);
            again = playAgain();
        } while (again);
        System.out.println("Thank you for playing our games. Bye!");
    }

}