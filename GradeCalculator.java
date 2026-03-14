public class GradeCalculator {

    // Static — no instance needed, pure utility
    public static double calculateAverage(int[] marks) {
        if (marks == null || marks.length == 0) return 0;
        int sum = 0;
        for (int m : marks) sum += m;
        return (double) sum / marks.length;
    }

    public static String assignGrade(double avg) {
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }

    public static String getRemarks(String grade) {
        return switch (grade) {
            case "A+" -> "Outstanding 🌟";
            case "A"  -> "Excellent ✅";
            case "B"  -> "Good 👍";
            case "C"  -> "Average 📘";
            case "D"  -> "Below Average ⚠️";
            default   -> "Fail ❌";
        };
    }
}