import java.util.ArrayList;
import java.util.Collections;

public class School {
    private String             schoolName;
    private ArrayList<Student> students;

    public School(String schoolName) {
        this.schoolName = schoolName;
        this.students   = new ArrayList<>();
    }

    // ── CRUD ────────────────────────────────────────────────
    public void addStudent(Student s) {
        students.add(s);
        System.out.println("✅ Student added: [" + s.getStudentId() + "] " + s.getName());
    }

    public boolean removeStudent(int studentId) {
        Student s = searchById(studentId);
        if (s == null) {
            System.out.println("❌ Student not found: ID " + studentId);
            return false;
        }
        students.remove(s);
        System.out.println("✅ Student removed: " + s.getName());
        return true;
    }

    public Student searchById(int studentId) {
        for (Student s : students)
            if (s.getStudentId() == studentId) return s;
        return null;
    }

    // ── Display ─────────────────────────────────────────────
    public void displayAll() {
        System.out.println("\n===== All Students — " + schoolName + " =====");
        if (students.isEmpty()) { System.out.println("No students found."); return; }
        for (Student s : students) s.displayDetails();
    }

    public void displayTopStudents(double minAverage) {
        System.out.println("\n===== Top Students (avg >= " + minAverage + ") =====");
        boolean found = false;
        ArrayList<Student> sorted = new ArrayList<>(students);
        Collections.sort(sorted);
        for (Student s : sorted) {
            if (s.getAverage() >= minAverage) {
                s.displayDetails();
                found = true;
            }
        }
        if (!found) System.out.println("No students meet the criteria.");
    }

    public void displaySortedByAverage() {
        System.out.println("\n===== Students Ranked by Average =====");
        if (students.isEmpty()) { System.out.println("No students found."); return; }
        ArrayList<Student> sorted = new ArrayList<>(students);
        Collections.sort(sorted);
        int rank = 1;
        for (Student s : sorted)
            System.out.printf("  #%d  [%d] %-20s  Avg: %.2f  Grade: %s%n",
                rank++, s.getStudentId(), s.getName(), s.getAverage(), s.getGrade());
    }

    // ── Getters ─────────────────────────────────────────────
    public int              getTotalStudents() { return students.size(); }
    public ArrayList<Student> getStudents()    { return students; }
    public String           getSchoolName()    { return schoolName; }

    public long getTopperCount() {
        return students.stream().filter(s -> s.getAverage() >= 80).count();
    }
}