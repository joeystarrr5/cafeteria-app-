import java.util.HashMap;
import java.util.Map;

public class StudentManager implements UserManager<Student> {
    private Map<String, Student> students;

    public StudentManager() {
        this.students = new HashMap<>();
    }

    @Override
    public boolean register(Student student) {
        if (students.containsKey(student.getId())) {
            return false;
        }
        students.put(student.getId(), student);
        return true;
    }

    @Override
    public Student get(String studentId) {
        return students.get(studentId);
    }

    public boolean registerStudent(String studentId, String name) {
        return register(new Student(studentId, name));
    }
}