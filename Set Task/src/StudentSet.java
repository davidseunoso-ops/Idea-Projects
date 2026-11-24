import java.util.HashSet;
import java.util.Set;

public class StudentSet {

    private final Set<String> students = new HashSet<>();

    public void addStudent(String name) {
        students.add(name);
    }

    public void removeStudent(String name) {
        students.remove(name);
    }

    public boolean containsStudent(String name) {
        return students.contains(name);
    }

    public int getNumberOfStudents() {
        return students.size();
    }

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public void clearStudents() {
        students.clear();
    }
}