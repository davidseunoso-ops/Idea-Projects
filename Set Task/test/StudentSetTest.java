import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentSetTest {

    private StudentSet studentSet;

    @BeforeEach
    public void setUp() {
        studentSet = new StudentSet();
    }

    @Test
    public void testThatSetIsEmptyWhenCreated() {
        assertTrue(studentSet.isEmpty());
    }

    @Test
    public void testThatStudentCanBeAdded() {
        studentSet.addStudent("David");

        assertTrue(studentSet.containsStudent("David"));
    }

    @Test
    public void testThatDuplicateStudentsCannotBeAdded() {
        studentSet.addStudent("David");
        studentSet.addStudent("David");

        assertEquals(1, studentSet.getNumberOfStudents());
    }

    @Test
    public void testThatStudentCanBeRemoved() {
        studentSet.addStudent("David");

        studentSet.removeStudent("David");

        assertFalse(studentSet.containsStudent("David"));
    }

    @Test
    public void testThatSetReturnsCorrectSize() {
        studentSet.addStudent("David");
        studentSet.addStudent("John");
        studentSet.addStudent("Mary");

        assertEquals(3, studentSet.getNumberOfStudents());
    }

    @Test
    public void testThatSetCanBeCleared() {
        studentSet.addStudent("David");
        studentSet.addStudent("John");

        studentSet.clearStudents();

        assertTrue(studentSet.isEmpty());
    }
}