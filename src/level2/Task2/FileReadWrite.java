package level2.Task2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class FileReadWrite {

    private static class Stats {
        long lines;
        long words;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("File Handling - Read and Write");

        System.out.print("Enter input file path: ");
        String inputPath = scanner.nextLine().trim();

        System.out.print("Enter output file path (will be created or overwritten): ");
        String outputPath = scanner.nextLine().trim();

        try {
            Stats stats = processFile(inputPath);
            writeOutput(outputPath, inputPath, stats);
            System.out.println("\nSuccess! Processed file: " + inputPath);
            System.out.println("Lines: " + stats.lines + ", Words: " + stats.words);
            System.out.println("Results written to: " + outputPath);
        } catch (FileNotFoundException e) {
            System.out.println("Error: Input file not found. Please check the path and try again.");
        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        }
    }

    // Reads the file and returns statistics
    private static Stats processFile(String inputPath) throws IOException {
        Stats stats = new Stats();
        try (BufferedReader reader = new BufferedReader(new FileReader(inputPath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                stats.lines++;
                // Split on whitespace; treat consecutive whitespace as one delimiter
                String[] parts = line.trim().isEmpty() ? new String[0] : line.trim().split("\\s+");
                stats.words += parts.length;
            }
        }
        return stats;
    }

    // Writes the statistics to an output file
    private static void writeOutput(String outputPath, String source, Stats stats) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            writer.write("Source file: " + source);
            writer.newLine();
            writer.write("Total lines: " + stats.lines);
            writer.newLine();
            writer.write("Total words: " + stats.words);
            writer.newLine();
        }
    }
}
