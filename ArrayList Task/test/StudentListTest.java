
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StudentListTest {

    private StudentList studentList;

    @BeforeEach
    public void setUp() {
        studentList = new StudentList();
    }

    @Test
    public void testThatArrayListIsEmptyWhenCreated() {
        assertTrue(studentList.isEmpty());
    }

    @Test
    public void testThatStudentCanBeAdded() {
        studentList.addStudent("David");

        assertTrue(studentList.containsStudent("David"));
    }

    @Test
    public void testThatMultipleStudentsCanBeAdded() {
        studentList.addStudent("David");
        studentList.addStudent("John");
        studentList.addStudent("Mary");

        assertEquals(3, studentList.getNumberOfStudents());
    }

    @Test
    public void testThatArrayListAllowsDuplicateStudents() {
        studentList.addStudent("David");
        studentList.addStudent("David");

        assertEquals(2, studentList.getNumberOfStudents());
    }

    @Test
    public void testThatStudentCanBeRetrievedUsingIndex() {
        studentList.addStudent("David");
        studentList.addStudent("John");

        assertEquals("John", studentList.getStudent(1));
    }

    @Test
    public void testThatStudentCanBeUpdated() {
        studentList.addStudent("David");

        studentList.updateStudent(0, "Daniel");

        assertEquals("Daniel", studentList.getStudent(0));
    }

    @Test
    public void testThatStudentCanBeRemoved() {
        studentList.addStudent("David");

        studentList.removeStudent("David");

        assertFalse(studentList.containsStudent("David"));
    }

    @Test
    public void testThatRemovingNonExistingStudentDoesNotChangeSize() {
        studentList.addStudent("David");

        studentList.removeStudent("John");

        assertEquals(1, studentList.getNumberOfStudents());
    }

    @Test
    public void testThatArrayListCanCheckIfStudentExists() {
        studentList.addStudent("David");

        assertTrue(studentList.containsStudent("David"));
        assertFalse(studentList.containsStudent("John"));
    }

    @Test
    public void testThatArrayListCanBeCleared() {
        studentList.addStudent("David");
        studentList.addStudent("John");

        studentList.clearStudents();

        assertTrue(studentList.isEmpty());
    }

    @Test
    public void testThatIndexOfReturnsFirstOccurrence() {
        studentList.addStudent("David");
        studentList.addStudent("John");
        studentList.addStudent("David");

        assertEquals(0, studentList.getStudentIndex("David"));
    }

    @Test
    public void testThatLastIndexOfReturnsLastOccurrence() {
        studentList.addStudent("David");
        studentList.addStudent("John");
        studentList.addStudent("David");

        assertEquals(2, studentList.getLastStudentIndex("David"));
    }

    @Test
    public void testThatStudentCanBeAddedAfterClearingList() {
        studentList.addStudent("David");

        studentList.clearStudents();
        studentList.addStudent("John");

        assertEquals(1, studentList.getNumberOfStudents());
        assertEquals("John", studentList.getStudent(0));
    }

    @Test
    public void testThatRemovingDuplicateRemovesOnlyFirstOccurrence() {
        studentList.addStudent("David");
        studentList.addStudent("John");
        studentList.addStudent("David");

        studentList.removeStudent("David");

        assertEquals(2, studentList.getNumberOfStudents());
        assertEquals("David", studentList.getStudent(1));
    }

    @Test
    public void testThatInvalidIndexThrowsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> {
            studentList.getStudent(0);
        });
    }
}
