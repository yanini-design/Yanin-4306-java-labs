/**
 * ConfigurableNumberGuessingGame lets the user choose the range of numbers
 * and the maximum number of tries for a number guessing game.
 *
 * Author: Yanin Insorn
 * ID: 693040430-6
 * Sec: 1
 * Last updated: 2026-12-07
 */
package insorn.yanin.lab3;

import java.util.Scanner;

public class ConfigurableNumberGuessingGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the min value:");
        int min = scanner.nextInt();

        int max;
        do {
            System.out.print("Enter the max value:");
            max = scanner.nextInt();
            if (max < min) {
                System.out.println(
                        "The max value must be at least equal to the min value and ask for the max value again");
            }
        } while (max < min);

        int maxTries;
        do {
            System.out.println("Enter the maximum number of tries:");
            maxTries = scanner.nextInt();
            if (maxTries < 1) {
                System.out.println("The maximum number of tries must be greater than 0");
            }
        } while (maxTries < 1);

        int answer;
        if (args.length == 1) {
            answer = Integer.parseInt(args[0]);
        } else {
            answer = min + (int) (Math.random() * (max - min + 1));
        }
        System.out.println("Welcome to a number guessing game!");

        int tries = 0;
        boolean guessed = false;

        while (tries < maxTries && !guessed) {
            System.out.print("Enter an integer between " + min + " and " + max + ":");
            int guess = scanner.nextInt();
            tries++;

            if (guess == answer) {
                System.out.println("Congratulations!");
                System.out.println("You have tried " + tries + (tries == 1 ? " time" : " times"));
                guessed = true;
            } else if (guess > answer) {
                System.out.println("Try a lower number!");
            } else {
                System.out.println("Try a higher number!");
            }

            if (tries >= maxTries && !guessed) {
                System.out.println(
                        "You have tried " + maxTries + (maxTries == 1 ? "time" : "  times. You ran out of guesses."));
                System.out.println("The answer is " + answer);
            }
        }
        scanner.close();
    }
}