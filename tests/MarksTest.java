import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class MarksTest {
    public static void main(String[] args) throws IOException {
        checkBoundary(75, "A", "B");
        checkBoundary(60, "B", "C");
        checkBoundary(50, "C", "D");
        checkBoundary(40, "D", "F");
        checkCsvRoundTrip();
        System.out.println("Grade, result and CSV checks passed.");
    }

    private static void checkBoundary(int mark, String grade, String lowerGrade) {
        Student exact = new Student("Exact", mark, mark, mark);
        Student below = new Student("Below", mark, mark, mark - 1);

        check(grade, exact.getGrade(), "grade at " + mark);
        check(lowerGrade, below.getGrade(), "grade just below " + mark);
        check("Pass", exact.getResult(), "result at " + mark);
        check(mark == 40 ? "Fail" : "Pass", below.getResult(), "result just below " + mark);
    }

    private static void checkCsvRoundTrip() throws IOException {
        List<Student> students = Arrays.asList(
                new Student("Sample One", 78, 64, 89),
                new Student("Sample Two", 30, 42, 47));
        Path file = Files.createTempFile("marks-test-", ".csv");
        try {
            MarksStorage.saveToFile(students, file.toString());
            List<Student> loaded = MarksStorage.loadFromFile(file.toString());

            check(students.size(), loaded.size(), "row count");
            for (int i = 0; i < students.size(); i++) {
                Student expected = students.get(i);
                Student actual = loaded.get(i);
                check(expected.getName(), actual.getName(), "name at row " + i);
                check(expected.getSub1(), actual.getSub1(), "subject 1 at row " + i);
                check(expected.getSub2(), actual.getSub2(), "subject 2 at row " + i);
                check(expected.getSub3(), actual.getSub3(), "subject 3 at row " + i);
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private static void check(Object expected, Object actual, String label) {
        if (!expected.equals(actual)) {
            throw new AssertionError(label + " expected " + expected + " but got " + actual);
        }
    }
}
