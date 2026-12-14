package insorn.yanin.lab4;

import java.util.Scanner;

/**
 * MatrixExplorer reads a matrix of integers and prints its elements in
 * different orders: by column, in a snake pattern, and along the main
 * diagonal. It also prints the row sums, the column sums, and the transposed
 * matrix.
 *
 * @author Yanin Insorn
 * @version 1.0
 */
public class MatrixExplorer {
    static int[][] matrix;
    static int numRows;
    static int numCols;
    static Scanner input = new Scanner(System.in);

    /**
     * Starts the program by reading a matrix and then printing it in
     * different ways, together with its row sums and column sums.
     *
     * @param args the program arguments, which are not used
     */
    public static void main(String[] args) {
        inputMatrix();
        showMatrix();
        showByColumn();
        showSnake();
        showMainDiagonal();
        printLabeled("Row sums:", computeRowSums());
        printLabeled("Column sums:", computeColumnSums());
        showTransposed();
    }

    /**
     * Reads the number of rows, the number of columns, and the elements of
     * the matrix from the user. The program ends with an error message if the
     * number of rows or columns is not positive.
     */
    public static void inputMatrix() {
        System.out.print("Enter the number of rows: ");
        numRows = input.nextInt();
        System.out.print("Enter the number of columns: ");
        numCols = input.nextInt();

        if (numRows < 1 || numCols < 1) {
            System.err.println("Error: The number of rows and columns must be positive");
            System.exit(1);
        }

        matrix = new int[numRows][numCols];
        for (int i = 0; i < numRows; i++) {
            System.out.print("Enter row " + (i + 1) + ": ");
            for (int j = 0; j < numCols; j++) {
                matrix[i][j] = input.nextInt();
            }
        }
    }

    /**
     * Prints the matrix row by row.
     */
    public static void showMatrix() {
        System.out.println("Matrix");
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                if (j > 0) {
                    System.out.print(" ");
                }
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
    }

    /**
     * Prints the elements of the matrix column by column, from top to bottom.
     */
    public static void showByColumn() {
        System.out.print("By column:");
        for (int j = 0; j < numCols; j++) {
            for (int i = 0; i < numRows; i++) {
                System.out.print(" " + matrix[i][j]);
            }
        }
        System.out.println();
    }

    /**
     * Prints the elements of the matrix in a snake pattern. The first row is
     * printed from left to right, the next row from right to left, and so on.
     */
    public static void showSnake() {
        System.out.print("Snake:");
        for (int i = 0; i < numRows; i++) {
            if (i % 2 == 0) {
                for (int j = 0; j < numCols; j++) {
                    System.out.print(" " + matrix[i][j]);
                }
            } else {
                for (int j = numCols - 1; j >= 0; j--) {
                    System.out.print(" " + matrix[i][j]);
                }
            }
        }
        System.out.println();
    }

    /**
     * Prints the elements on the main diagonal of the matrix, which are the
     * elements whose row index is equal to the column index.
     */
    public static void showMainDiagonal() {
        System.out.print("Main diagonal:");
        int size = Math.min(numRows, numCols);
        for (int i = 0; i < size; i++) {
            System.out.print(" " + matrix[i][i]);
        }
        System.out.println();
    }

    /**
     * Computes the sum of each row of the matrix.
     *
     * @return an array that keeps the sum of each row
     */
    public static int[] computeRowSums() {
        int[] sums = new int[numRows];
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                sums[i] += matrix[i][j];
            }
        }
        return sums;
    }

    /**
     * Computes the sum of each column of the matrix.
     *
     * @return an array that keeps the sum of each column
     */
    public static int[] computeColumnSums() {
        int[] sums = new int[numCols];
        for (int j = 0; j < numCols; j++) {
            for (int i = 0; i < numRows; i++) {
                sums[j] += matrix[i][j];
            }
        }
        return sums;
    }

    /**
     * Prints a label followed by the values of an array on one line.
     *
     * @param label  the text to print before the values
     * @param values the values to print
     */
    public static void printLabeled(String label, int[] values) {
        System.out.print(label);
        for (int i = 0; i < values.length; i++) {
            System.out.print(" " + values[i]);
        }
        System.out.println();
    }

    /**
     * Prints the transposed matrix, in which the rows of the original matrix
     * become columns.
     */
    public static void showTransposed() {
        System.out.println("Transposed:");
        for (int j = 0; j < numCols; j++) {
            for (int i = 0; i < numRows; i++) {
                if (i > 0) {
                    System.out.print(" ");
                }
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
    }

}
