package insorn.yanin.lab4;

import java.util.Locale;
import java.util.Scanner;

/**
 * SectionScores reads quiz scores for several sections into a jagged array.
 * Each section can have a different number of students. The program prints the
 * scores and the average of each section, and the highest score with its
 * section.
 *
 * @author Yanin Insorn
 * @version 1.0
 */
public class SectionScores {
    static Scanner input = new Scanner(System.in);

    /**
     * Starts the program by reading the scores and then printing the report.
     *
     * @param args the program arguments, which are not used
     */
    public static void main(String[] args) {
        int[][] scores = readScores();
        printReport(scores);
    }

    /**
     * Reads the number of sections, the number of students in each section,
     * and their scores from the user. The program ends with an error message
     * if the number of sections or students is not positive.
     *
     * @return a jagged array in which each row keeps the scores of one section
     */
    public static int[][] readScores() {
        System.out.print("Enter the number of sections: ");
        int numSections = input.nextInt();
        if (numSections < 1) {
            System.err.println("Error: The number of sections must be positive");
            System.exit(1);
        }

        int[][] scores = new int[numSections][];
        for (int i = 0; i < numSections; i++) {
            System.out.print("Enter the number of students in section " + (i + 1) + ": ");
            int numStudents = input.nextInt();
            if (numStudents < 1) {
                System.err.println("Error: The number of students must be positive");
                System.exit(1);
            }
            scores[i] = new int[numStudents];
            System.out.print("Enter the scores for section " + (i + 1) + ": ");
            for (int j = 0; j < numStudents; j++) {
                scores[i][j] = input.nextInt();
            }
        }
        return scores;
    }

    /**
     * Calculates the average score of one section.
     *
     * @param sectionScores the scores of the students in the section
     * @return the average score of the section
     */
    public static double calculateAverage(int[] sectionScores) {
        int sum = 0;
        for (int i = 0; i < sectionScores.length; i++) {
            sum += sectionScores[i];
        }
        return (double) sum / sectionScores.length;
    }

    /**
     * Prints the scores and the average of each section, and then prints the
     * highest score with its section. If the highest score appears more than
     * once, the first section that has it is shown.
     *
     * @param scores the scores of all sections
     */
    public static void printReport(int[][] scores) {
        int highest = scores[0][0];
        int highestSection = 1;

        for (int i = 0; i < scores.length; i++) {
            System.out.print("Section " + (i + 1) + ":");
            for (int j = 0; j < scores[i].length; j++) {
                System.out.print(" " + scores[i][j]);
                if (scores[i][j] > highest) {
                    highest = scores[i][j];
                    highestSection = i + 1;
                }
            }
            System.out.println(" (average "
                    + String.format(Locale.US, "%.2f", calculateAverage(scores[i])) + ")");
        }

        System.out.println("Highest score: " + highest + " (section " + highestSection + ")");
    }

}
