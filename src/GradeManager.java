public class GradeManager {

    // --- QUESTION 1 METHODS ---

    public static void executeGradeReport(double score) {
        // Step 1: Call ValidateScore
        if (!ValidateScore(score)) {
            System.out.println("invalid score");
            return;
        }

        // Step 2: Call CalculateLetterGrade and store results
        char grade = CalculateLetterGrade(score);

        // Step 3: Pass grade to displayPerformanceMessage
        displayPerformanceMessage(grade);
    }

    public static boolean ValidateScore(double score) {
        return score >= 0 && score <= 100;
    }

    public static char CalculateLetterGrade(double score) {
        if (score >= 90) return 'A';
        if (score >= 80) return 'B';
        if (score >= 70) return 'C';
        if (score >= 60) return 'D';
        return 'F';
    }

    public static void displayPerformanceMessage(char grade) {
        System.out.println("Final Grade: " + grade);
    }

    // --- QUESTION 2 METHODS (Overloading) ---

    // Version 1: 2 parameters
    public static double calculateClassAverage(double score1, double score2) {
        return (score1 + score2) / 2.0;
    }

    // Version 2: 3 parameters
    public static double calculateClassAverage(double score1, double score2, double score3) {
        return (score1 + score2 + score3) / 3.0;
    }

    // Version 3: Array parameter
    public static double calculateClassAverage(double[] scores) {
        if (scores.length == 0) return 0.0;
        double sum = 0;
        for (double score : scores) {
            sum += score;
        }
        return sum / scores.length;
    }
}