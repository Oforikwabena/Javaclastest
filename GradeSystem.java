public class GradeSystem {

    public void executeGradeReport(double score) {
        if (!validateScore(score)) {
            System.out.println("Invalid Score: " + score);
            return;
        }

        String grade;
        if (score >= 90) grade = "A";
        else if (score >= 80) grade = "B";
        else if (score >= 70) grade = "C";
        else if (score >= 60) grade = "D";
        else grade = "F";

        System.out.println("Score: " + score + " | Grade: " + grade);
    }

    private boolean validateScore(double score) {
        return score >= 0 && score <= 100;
    }

    public static void main(String[] args) {
        GradeSystem system = new GradeSystem();
        system.executeGradeReport(85.5);
        system.executeGradeReport(105);
        system.executeGradeReport(-5);
    }
}