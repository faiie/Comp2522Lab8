package ca.bcit.comp2522.lab8;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads words from a UTF-8 text file.
 *
 * @author Raphael Berthaud
 * @author Faida Espiritu
 * @version 1.0
 */
public final class WordList
{
    private final Path filePath;

    /**
     * Constructs a WordList.
     *
     * @param filePath path to the source file
     */
    public WordList(final Path filePath)
    {
        this.filePath = filePath;
    }

    /**
     * Loads all words from the file.
     *
     * @return list of words
     * @throws IOException if reading fails
     */
    public List<String> loadWords() throws IOException
    {
        final List<String> words;

        words = new ArrayList<>();

        if (!Files.exists(filePath))
        {
            throw new IllegalStateException("Missing file: " + filePath);
        }

        try (final java.io.BufferedReader reader =
                     Files.newBufferedReader(filePath, StandardCharsets.UTF_8))
        {
            String line;

            line = reader.readLine();

            while (line != null)
            {
                final String trimmedLine;

                trimmedLine = line.trim();

                if (!trimmedLine.isEmpty())
                {
                    words.add(trimmedLine);
                }

                line = reader.readLine();
            }
        }

        if (words.isEmpty())
        {
            throw new IllegalStateException("countries.txt is empty.");
        }

        return words;
    }
}
