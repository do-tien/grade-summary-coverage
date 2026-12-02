package vn.edu.phenikaa.grades;

/**
 * Summarizes a list of exam scores (0..100).
 *
 * <p>Contains a loop and branch statements, which is what the lab asks for.
 */
public final class GradeService {

    private GradeService() {
    }

    /**
     * @param scores exam scores; {@code null} means "no data"
     * @return one of {@code NO_DATA}, {@code INVALID}, {@code EXCELLENT}, {@code PASS}, {@code FAIL}
     */
    public static String summarize(int[] scores) {
        if (scores == null || scores.length == 0) {
            return "NO_DATA";
        }

        int total = 0;
        for (int score : scores) {
            if (score < 0 || score > 100) {
                return "INVALID";
            }
            total += score;
        }

        double average = (double) total / scores.length;
        if (average >= 90) {
            return "EXCELLENT";
        }
        if (average >= 60) {
            return "PASS";
        }
        return "FAIL";
    }
}
