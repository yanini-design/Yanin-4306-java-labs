/**
 * NumberGuessingGames lets the user play a number guessing game several
 * times with a chosen range and maximum number of tries.
 *
 * Author: Yanin Insorn
 * ID: 693040430-6
 * Sec: 1
 * Last updated: 2026-12-07
 */
package insorn.yanin.lab3;

import java.util.Scanner;

public class NumberGuessingGames {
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

        while (true) {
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

                if (guess < min || guess > max) {
                    System.out.println("The number must be between " + min + " and " + max + ":");
                } else {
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
            }

            if (guessed) {
                System.out.println("You have tried " + tries + (tries == 1 ? " time." : " times."));
            } else {
                System.out.println("You have tried " + maxTries + (maxTries == 1 ? " time." : "  times.")
                        + " You ran out of guesses.");
                System.out.println("The answer is " + answer);
            }
            System.out.print("Want to play again (Y or y):");
            String reply = scanner.next();
            if (reply.equals("y") || reply.equals("Y")) {
            } else {
                System.out.println("Thank you for playing our games. Bye!");
                break;
            }
        }
        scanner.close();
    }

}