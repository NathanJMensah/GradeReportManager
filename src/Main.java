public class Main {
    public static void main(String[] args) {
        // Test Question 1
        System.out.println("Testing Grade Report:");
        GradeManager.executeGradeReport(88.5);

        System.out.println("--------------------");

        // Test Question 2
        System.out.println("Testing Averages:");

        double avg1 = GradeManager.calculateClassAverage(80, 90);
        System.out.println("Version 1 (2 scores): " + avg1);

        double avg2 = GradeManager.calculateClassAverage(70, 80, 90);
        System.out.println("Version 2 (3 scores): " + avg2);

        double[] myScores = {100, 90, 80, 70};
        double avg3 = GradeManager.calculateClassAverage(myScores);
        System.out.println("Version 3 (Array): " + avg3);
    }
}