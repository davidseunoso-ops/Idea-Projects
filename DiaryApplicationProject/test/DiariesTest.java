import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DiariesTest {

    @Test
    public void testThatDiaryCanBeAddedToDiaries() {
        Diaries diaries = new Diaries();

        diaries.add("David", "David@221");

        Diary diary = diaries.findByUsername("David");

        Assertions.assertNotNull(diary);
        Assertions.assertEquals("David", diary.getUsername());
    }

    @Test
    public void testThatDiaryCanBeDeleted_WithCorrectCredentials() {
        Diaries diaries = new Diaries();

        diaries.add("David", "David@221");

        diaries.delete("David", "David@221");

        Assertions.assertNull(diaries.findByUsername("David"));
    }

    @Test
    public void testThatDiaryCanBeFound_ByUsername() {
        Diaries diaries = new Diaries();

        diaries.add("David", "David@221");
        diaries.add("John", "John@123");

        Diary diary = diaries.findByUsername("John");

        Assertions.assertNotNull(diary);
        Assertions.assertEquals("John", diary.getUsername());
    }

    @Test
    public void testThatDiaryCannotBeFound_WhenUsernameDoesNotExist() {
        Diaries diaries = new Diaries();

        Diary diary = diaries.findByUsername("UnknownUser");

        Assertions.assertNull(diary);
    }

    @Test
    public void testThatDuplicateUsernameCannotBeAdded() {
        Diaries diaries = new Diaries();

        diaries.add("David", "David@221");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            diaries.add("David", "DifferentPassword");
        });

        Assertions.assertEquals(1, diaries.getNumberOfDiaries());
    }

    @Test
    public void testThatDiaryCannotBeDeleted_WhenDiaryDoesNotExist() {
        Diaries diaries = new Diaries();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            diaries.delete("UnknownUser", "password123");
        });

        Assertions.assertEquals(0, diaries.getNumberOfDiaries());
    }

    @Test
    public void testThatDiaryCannotBeDeleted_WithIncorrectPassword() {
        Diaries diaries = new Diaries();

        diaries.add("David", "David@221");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            diaries.delete("David", "wrongPassword");
        });

        Assertions.assertNotNull(diaries.findByUsername("David"));
    }

    @Test
    public void testThatMultipleDiariesCanExistIndependently() {
        Diaries diaries = new Diaries();

        diaries.add("David", "David@221");
        diaries.add("John", "John@123");
        diaries.add("Mary", "Mary@456");

        Assertions.assertEquals(3, diaries.getNumberOfDiaries());

        diaries.delete("John", "John@123");

        Assertions.assertEquals(2, diaries.getNumberOfDiaries());
        Assertions.assertNotNull(diaries.findByUsername("David"));
        Assertions.assertNull(diaries.findByUsername("John"));
        Assertions.assertNotNull(diaries.findByUsername("Mary"));
    }

    @Test
    public void testThatEmptyUsernameCannotBeAdded() {
        Diaries diaries = new Diaries();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            diaries.add("", "David@221");
        });
    }

    @Test
    public void testThatEmptyPasswordCannotBeAdded() {
        Diaries diaries = new Diaries();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            diaries.add("David", "");
        });
    }
}
