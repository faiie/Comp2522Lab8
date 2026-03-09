package ca.bcit.comp2522.lab8;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.util.List;


/**
 * Main class for the Lucky Vault Country game.
 *
 * @author Raphael Berthaud
 * @author Faida Espiritu
 * @version 1.0
 */
public final class Game
{
    private static final Path COUNTRIES_FILE = Path.of("data", "countries.txt");
    private static final Path HIGHSCORE_FILE = Path.of("data", "highscore.txt");
    private static final Path LOGS_FOLDER = Path.of("data", "logs");
    private static final String MODE = "COUNTRY";
    private static final String QUIT_COMMAND = "QUIT";


    /**
     * Program entry point.
     *
     * @param args command line arguments (unused)
     */
    public static void main(final String[] args)
    {
        try
        {
            runGame();
        }
        catch (final IOException e)
        {
            System.out.println("I/O error: " + e.getMessage());
        }
        catch (final IllegalStateException e)
        {
            System.out.println(e.getMessage());
        }
    }

    /*
     * Runs the main game loop.
     *
     * @throws IOException if a file operation fails
     */
    private static void runGame() throws IOException
    {
        final WordList wordList;
        final List<String> countries;
        final HighScoreService highScoreService;
        final Random random;
        final String secret;
        final String secretLower;
        final int bestScore;

        wordList = new WordList(COUNTRIES_FILE);
        countries = wordList.loadWords();

        if (countries.isEmpty())
        {
            throw new IllegalStateException("countries.txt is empty.");
        }

        highScoreService = new HighScoreService(HIGHSCORE_FILE, MODE);

        random = new Random();
        secret = countries.get(random.nextInt(countries.size()));
        secretLower = secret.toLowerCase();

        bestScore = highScoreService.readBestScore();

        try (final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
             final LoggerService loggerService = new LoggerService(LOGS_FOLDER, MODE))
        {
            int attempts;

            attempts = 0;

            System.out.println("LUCKY VAULT — COUNTRY MODE. Type QUIT to exit.");
            System.out.println("Secret word length: " + secretLower.length());

            if (bestScore == -1)
            {
                System.out.println("Current best: —");
            }
            else
            {
                System.out.println("Current best: " + bestScore + " attempts");
            }

            while (true)
            {
                System.out.print("Your guess: ");

                final String input;
                final String guess;
                final String guessLower;

                input = scanner.nextLine();
                guess = input.trim();

                if (guess.equalsIgnoreCase(QUIT_COMMAND))
                {
                    System.out.println("Bye!");
                    return;
                }

                if (guess.isEmpty())
                {
                    System.out.println("Empty guess. Try again.");
                    continue;
                }

                attempts++;
                guessLower = guess.toLowerCase();

                if (guessLower.length() != secretLower.length())
                {
                    loggerService.logGuess(guess, "wrong_length");
                    System.out.println("Wrong length (" + guessLower.length()
                            + "). Need " + secretLower.length() + ".");
                }
                else if (guessLower.equals(secretLower))
                {
                    loggerService.logGuess(guess, "CORRECT in " + attempts);
                    System.out.println("Correct in " + attempts
                            + " attempts! Word was: " + secretLower);

                    if (bestScore == -1 || attempts < bestScore)
                    {
                        highScoreService.writeBestScore(attempts);
                        System.out.println("NEW BEST for COUNTRY mode!");
                    }

                    return;
                }
                else
                {
                    final int matches;

                    matches = countMatches(guessLower, secretLower);

                    loggerService.logGuess(guess, "matches=" + matches);
                    System.out.println("Not it. " + matches
                            + " letter(s) correct (right position).");
                }
            }
        }
    }

    /*
     * Counts how many letters match the secret word in the correct position.
     *
     * @param guess the player's guess
     * @param secret the secret country
     * @return the number of matching letters
     */
    private static int countMatches(final String guess,
                                    final String secret)
    {
        int matches;

        matches = 0;

        for (int i = 0; i < guess.length(); i++)
        {
            if (guess.charAt(i) == secret.charAt(i))
            {
                matches++;
            }
        }

        return matches;
    }
}
