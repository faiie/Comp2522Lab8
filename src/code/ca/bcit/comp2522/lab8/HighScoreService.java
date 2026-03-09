package ca.bcit.comp2522.lab8;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Reads and writes the high score for a game mode.
 *
 * @author Raphael Berthaud
 * @author Faida Espiritu
 * @version 1.0
 */
public final class HighScoreService
{
    private final Path highScorePath;
    private final String modeName;

    /**
     * Constructs a high score service.
     *
     * @param highScorePath path to the high score file
     * @param modeName game mode name
     */
    public HighScoreService(final Path highScorePath,
                            final String modeName)
    {
        this.highScorePath = highScorePath;
        this.modeName = modeName;
    }

    /**
     * Reads the best score.
     *
     * @return best score, or -1 if missing/malformed
     * @throws IOException if reading fails
     */
    public int readBestScore() throws IOException
    {
        if (!Files.exists(highScorePath))
        {
            return -1;
        }

        try (final BufferedReader reader =
                     Files.newBufferedReader(highScorePath, StandardCharsets.UTF_8))
        {
            final String line;

            line = reader.readLine();

            if (line == null)
            {
                return -1;
            }

            final String expectedPrefix;

            expectedPrefix = modeName + "=";

            if (!line.startsWith(expectedPrefix))
            {
                return -1;
            }

            final String scorePart;

            scorePart = line.substring(expectedPrefix.length()).trim();

            try
            {
                return Integer.parseInt(scorePart);
            }
            catch (final NumberFormatException e)
            {
                return -1;
            }
        }
    }

    /**
     * Writes a new best score.
     *
     * @param attempts best number of attempts
     * @throws IOException if writing fails
     */
    public void writeBestScore(final int attempts) throws IOException
    {

        try (final BufferedWriter writer =
                     Files.newBufferedWriter(highScorePath, StandardCharsets.UTF_8))
        {
            writer.write(modeName + " game attempts = " + attempts);
            writer.newLine();
        }
    }


}
