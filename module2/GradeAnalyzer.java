import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer {

    // Tracks invalid lines encountered during readScores
    private static int invalidLinesSkipped = 0;

    public static void main(String[] args) {
        // Supports optional command-line filename, defaulting to "scores.txt"
        String inputFile = (args.length > 0) ? args[0] : "scores.txt";
        String outputFile = "report.txt";

        // Step 1: Read scores from file
        ArrayList<Integer> scores = readScores(inputFile);

        // Handle empty file or file with no valid scores gracefully
        if (scores.isEmpty()) {
            System.out.println("No valid scores found in " + inputFile + ". Report not generated.");
            return;
        }

        // Step 2: Calculate statistics
        double avg = calculateAverage(scores);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        for (int score : scores) {
            if (score > highest) {
                highest = score;
            }
            if (score < lowest) {
                lowest = score;
            }
        }

        // Step 3: Write and print report
        writeReport(scores, avg, highest, lowest, outputFile);
    }

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        ArrayList<Integer> scores = new ArrayList<>();
        invalidLinesSkipped = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();

                // Skip blank lines
                if (trimmed.isEmpty()) {
                    continue;
                }

                try {
                    int score = Integer.parseInt(trimmed);
                    if (score < 0 || score > 100) {
                        System.out.println("Warning (line " + lineNumber + "): Score out of range (0-100) -> \"" + trimmed + "\"");
                        invalidLinesSkipped++;
                    } else {
                        scores.add(score);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Warning (line " + lineNumber + "): Invalid number -> \"" + trimmed + "\"");
                    invalidLinesSkipped++;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Could not find file \"" + filename + "\".");
        } catch (IOException e) {
            System.out.println("Error reading file \"" + filename + "\": " + e.getMessage());
        }

        return scores;
    }

    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        if (scores.isEmpty()) {
            return 0.0;
        }

        double total = 0.0;
        for (int score : scores) {
            total += score;
        }
        return total / scores.size();
    }

    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;

        for (int score : scores) {
            if (score >= 90) {
                countA++;
            } else if (score >= 80) {
                countB++;
            } else if (score >= 70) {
                countC++;
            } else if (score >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        StringBuilder report = new StringBuilder();
        report.append("=== Grade Analysis Report ===\n");
        report.append(String.format("%-24s %d%n", "Total scores processed:", scores.size()));
        report.append(String.format("%-24s %d%n", "Invalid lines skipped:", invalidLinesSkipped));
        report.append(String.format("%-24s %.2f%n", "Average score:", avg));
        report.append(String.format("%-24s %d%n", "Highest score:", high));
        report.append(String.format("%-24s %d%n", "Lowest score:", low));
        report.append("\nGrade distribution:\n");
        report.append(String.format("  %-14s %d%n", "A (90-100):", countA));
        report.append(String.format("  %-14s %d%n", "B (80-89):", countB));
        report.append(String.format("  %-14s %d%n", "C (70-79):", countC));
        report.append(String.format("  %-14s %d%n", "D (60-69):", countD));
        report.append(String.format("  %-14s %d%n", "F (below 60):", countF));

        String finalReport = report.toString();

        // Print to terminal
        System.out.println();
        System.out.print(finalReport);

        // Write to output file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write(finalReport);
        } catch (IOException e) {
            System.out.println("Error writing report to \"" + outputFile + "\": " + e.getMessage());
        }
    }
}