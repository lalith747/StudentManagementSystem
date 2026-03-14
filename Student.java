import java.util.Arrays;

public class Student implements Comparable<Student> {
    private int    studentId;
    private String name;
    private int[]  marks;
    private double average;
    private String grade;

    public Student(int studentId, String name, int[] marks) {
        setMarks(marks);   // validates first
        this.studentId = studentId;
        this.name      = name;
        this.average   = GradeCalculator.calculateAverage(marks);
        this.grade     = GradeCalculator.assignGrade(this.average);
    }

    // Getters
    public int    getStudentId() { return studentId; }
    public String getName()      { return name; }
    public int[]  getMarks()     { return marks; }
    public double getAverage()   { return average; }
    public String getGrade()     { return grade; }

    // Setter with validation
    public void setMarks(int[] marks) {
        for (int m : marks)
            if (m < 0 || m > 100)
                throw new IllegalArgumentException(
                    "Invalid mark: " + m + ". Marks must be between 0 and 100.");
        this.marks   = marks;
        this.average = GradeCalculator.calculateAverage(marks);
        this.grade   = GradeCalculator.assignGrade(this.average);
    }

    public void setName(String name) { this.name = name; }

    // For sorting by average (highest first)
    @Override
    public int compareTo(Student other) {
        return Double.compare(other.average, this.average);
    }

    public void displayDetails() {
        System.out.println("==========================================");
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Marks      : " + Arrays.toString(marks));
        System.out.printf ("Average    : %.2f%n", average);
        System.out.println("Grade      : " + grade);
        System.out.println("Remarks    : " + GradeCalculator.getRemarks(grade));
        System.out.println("==========================================");
    }
}