/**
* NumberGuessingGame lets the user guess a number between 1 and 20
 * within a maximum of 5 tries.
 *
 * Author: Yanin Insorn
 * ID: 693040430-6
 * Sec: 1
 * Last updated: 2026-12-07
 */
package insorn.yanin.lab3;

import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {

        final int MIN = 1;
        final int MAX = 20;
        final int MAX_TRIES = 5;

        int answer;
        if (args.length == 1) {
            answer = Integer.parseInt(args[0]);
        } else {
            answer = MIN + (int) (Math.random() * (MAX - MIN + 1));
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to a number guessing game!");

        int tries = 0;
        boolean guessed = false;

        while (tries < MAX_TRIES && !guessed) {
            System.out.print("Enter an integer between 1 and 20:");
            int guess = scanner.nextInt();
            tries++;

            if (guess == answer) {
                System.out.println("Congratulations!");
                guessed = true;
            } else if (guess > answer) {
                System.out.println("Try a lower number!");
            } else {
                System.out.println("Try a higher number!");
            }
        }

        if (guessed) {
            if (tries == 1) {
                System.out.println("You have tried " + tries + " time");
            } else {
                System.out.println("You have tried " + tries + " times");
            }
        } else {
            System.out.println("You have tried 5 times. You ran out of guesses");
            System.out.println("The answer is " + answer);
        }

        scanner.close();

    }
}