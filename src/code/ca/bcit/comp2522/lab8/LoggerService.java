package ca.bcit.comp2522.lab8;

import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Creates and writes session log files.
 *
 * @author Raphael Berthaud
 * @author Faida Espiritu
 * @version 1.0
 */
public final class LoggerService implements Closeable
{
    private static final DateTimeFormatter FILE_DATE_FORMAT;
    private static final DateTimeFormatter LINE_DATE_FORMAT;

    static
    {
        FILE_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
        LINE_DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    }

    private final BufferedWriter writer;

    /**
     * Constructs a logger service and opens the log file.
     *
     * @param logsDirectoryPath log directory path
     * @param modeName game mode name
     * @throws IOException if opening fails
     */
    public LoggerService(final Path logsDirectoryPath,
                         final String modeName) throws IOException
    {
        final LocalDateTime now;
        final String fileName;
        final Path logFilePath;

        Files.createDirectories(logsDirectoryPath);

        now = LocalDateTime.now();
        fileName = now.format(FILE_DATE_FORMAT) + "_" + modeName + ".txt";
        logFilePath = logsDirectoryPath.resolve(fileName);
        writer = Files.newBufferedWriter(logFilePath, StandardCharsets.UTF_8);
    }

    /**
     * Logs one guess line.
     *
     * @param guess guessed value
     * @param outcome guess outcome
     * @throws IOException if writing fails
     */
    public void logGuess(final String guess,
                         final String outcome) throws IOException
    {
        final String timestamp;

        timestamp = LocalDateTime.now().format(LINE_DATE_FORMAT);

        writer.write(timestamp + " | " + guess + " | " + outcome);
        writer.newLine();
        writer.flush();
    }

    @Override
    public void close() throws IOException
    {
        writer.close();
    }
}