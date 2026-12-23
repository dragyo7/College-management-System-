import dao.StudentDAO;
import java.nio.file.*;
import java.util.*;
import model.Student;
import service.AdmissionService;

/**
 * Runs the student queries and the merit list against a real MySQL database.
 * Point DB_URL, DB_USER and DB_PASSWORD at a throwaway database: it adds three students.
 */
public class StudentDAOTest {
    static void check(boolean ok, String what) {
        if (!ok) throw new AssertionError(what);
        System.out.println("ok  " + what);
    }

    static Student student(String name, double marks12, String category) {
        Student s = new Student(name, "Test", name.toLowerCase() + "@example.com");
        s.setRegistrationNo("T-" + name);
        s.setDateOfBirth(new Date(0));
        s.setGender("F");
        s.setMarks10th(80);
        s.setMarks12th(marks12);
        s.setCategory(category);
        s.setActive(true);
        return s;
    }

    public static void main(String[] args) throws Exception {
        StudentDAO dao = new StudentDAO();
        int id = dao.save(student("Asha", 91, "GENERAL")).getId();
        dao.save(student("Bina", 62, "OBC"));
        dao.save(student("Chitra", 91, "SC"));

        check(dao.getAllStudents().size() == 3, "list all");
        check(dao.searchStudents("Asha").size() == 1, "search by name");
        check(dao.findByActiveStatus(true).size() == 3, "filter active");

        Student asha = dao.findById(id);
        asha.setCity("Nagpur");
        dao.save(asha);
        check("Nagpur".equals(dao.findById(id).getCity()), "update");

        check(dao.getAllStudentsSorted("marks_12th").get(2).getFirstName().equals("Bina"), "sort by marks");
        check(dao.getAllStudentsSorted("no_such_column; DROP TABLE Students").size() == 3, "unknown sort key is ignored");

        new AdmissionService().generateMeritList();
        List<String> rows = Files.readAllLines(Paths.get("merit_list.csv"));
        check(rows.get(1).startsWith("1,Chitra") && rows.get(2).startsWith("2,Asha") && rows.get(3).startsWith("3,Bina"),
                "merit list: marks first, category breaks the tie");
    }
}
