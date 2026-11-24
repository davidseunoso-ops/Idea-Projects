
import java.util.ArrayList;

public class StudentList {

    private final ArrayList<String> students = new ArrayList<>();

    public void addStudent(String name) {
        students.add(name);
    }

    public String getStudent(int index) {
        return students.get(index);
    }

    public void updateStudent(int index, String name) {
        students.set(index, name);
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

    public int getStudentIndex(String name) {
        return students.indexOf(name);
    }

    public int getLastStudentIndex(String name) {
        return students.lastIndexOf(name);
    }
}
