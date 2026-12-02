package vn.edu.phenikaa.grades;

import java.util.Scanner;

/** CLI: reads comma-separated scores from arguments or stdin and prints the summary. */
public final class GradeApp {

    private GradeApp() {
    }

    public static void main(String[] args) {
        String raw = args.length > 0 ? String.join(",", args) : readLine();
        try {
            System.out.println(GradeService.summarize(parse(raw)));
        } catch (NumberFormatException e) {
            System.err.println("Invalid input: " + raw);
            System.exit(2);
        }
    }

    static int[] parse(String raw) {
        String trimmed = raw == null ? "" : raw.trim();
        if (trimmed.isEmpty()) {
            return new int[0];
        }
        String[] parts = trimmed.split(",");
        int[] scores = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            scores[i] = Integer.parseInt(parts[i].trim());
        }
        return scores;
    }

    private static String readLine() {
        System.out.print("Enter scores (comma-separated): ");
        Scanner scanner = new Scanner(System.in);
        return scanner.hasNextLine() ? scanner.nextLine() : "";
    }
}
