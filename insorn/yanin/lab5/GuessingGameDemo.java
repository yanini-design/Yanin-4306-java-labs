package insorn.yanin.lab5;

/**
 * Shows how to use GuessingGame.
 *
 * @author Yanin Insorn
 * @version 1.0
 */
public class GuessingGameDemo {
    /**
     * Creates and plays some games.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        GuessingGame easy = new GuessingGame(1, 5, 3, 4);
        GuessingGame hard = new GuessingGame(1, 20, 4, 13);
        System.out.println("Games created: " + GuessingGame.getNumGames());
        System.out.println("Easy: " + easy);
        System.out.println("Hard: " + hard);

        easy.playGame();
        System.out.println("Total of your guesses: " + easy.guessTotal());
        System.out.println("Highest guess: " + easy.guessMax());

        hard.playGame();
        System.out.println("Total of your guesses: " + hard.guessTotal());
        System.out.println("Highest guess: " + hard.guessMax());

        GuessingGame quick = new GuessingGame();
        GuessingGame wide = new GuessingGame(1, 100);
        System.out.println("Quick: " + quick);
        System.out.println("Wide: " + wide);
        System.out.println("Games created: " + GuessingGame.getNumGames());
    }
}