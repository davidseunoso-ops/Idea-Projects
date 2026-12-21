import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class DiaryTest {

    @Test
    public void testThatDiaryIsEmpty_WhenCreated() {
        Diary diary = new Diary("David", "David@221");

        Assertions.assertEquals(0, diary.getNumberOfEntries());
    }

    @Test
    public void testThatDiaryCanCreateEntry_WhenUnlocked() {
        Diary diary = new Diary("David", "David@221");

        diary.createEntry("First Day at Semicolon", "Meeting my Cohort Members.");

        Assertions.assertEquals(1, diary.getNumberOfEntries());
    }

    @Test
    public void testThatDiaryCanCreateMultipleEntries() {
        Diary diary = new Diary("David", "David@221");

        diary.createEntry("First Day at Semicolon", "Meeting my Cohort Members");
        diary.createEntry("First Class in Semicolon", "Introduction to Design Thinking");
        diary.createEntry("Programming Journey", "Introduction to Programming Concepts");

        Assertions.assertEquals(3, diary.getNumberOfEntries());
    }

    @Test
    public void testThatDiaryCanBeLocked() {
        Diary diary = new Diary("David", "David@221");

        diary.lockDiary();

        Assertions.assertTrue(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeUnlocked_WithCorrectPassword() {
        Diary diary = new Diary("David", "David@221");

        diary.lockDiary();
        diary.unlockDiary("David@221");

        Assertions.assertFalse(diary.isLocked());
    }

    @Test
    public void testThatDiaryCannotBeUnlocked_WithIncorrectPassword() {
        Diary diary = new Diary("David", "David@221");

        diary.lockDiary();

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            diary.unlockDiary("wrongPassword");
        });

        Assertions.assertTrue(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanFindEntry_ById() {
        Diary diary = new Diary("David", "David@221");

        diary.createEntry("Java", "Learning OOP");

        Entry entry = diary.findEntryById(1);

        Assertions.assertNotNull(entry);
        Assertions.assertEquals("Java", entry.getTitle());
        Assertions.assertEquals("Learning OOP", entry.getBody());
    }

    @Test
    public void testThatDiaryCanUpdateEntry() {
        Diary diary = new Diary("David", "David@221");

        diary.createEntry("Java", "Learning OOP");

        diary.updateEntry(1, "Advanced Programming Concept in Java", "Layered Architecture");

        Entry updated = diary.findEntryById(1);

        Assertions.assertEquals("Advanced Programming Concept in Java", updated.getTitle());
        Assertions.assertEquals("Layered Architecture", updated.getBody());
    }

    @Test
    public void testThatDiaryCanDeleteEntry() {
        Diary diary = new Diary("David", "David@221");

        diary.createEntry("Java", "Learning OOP");
        diary.deleteEntry(1);

        Assertions.assertEquals(0, diary.getNumberOfEntries());
    }

    @Test
    public void testThatEntryIdsAreDifferent() {
        Diary diary = new Diary("David", "David@221");

        diary.createEntry("Java", "Learning OOP");
        diary.createEntry("Python", "Learning Python");

        Assertions.assertNotEquals(
                diary.findEntryById(1).getId(),
                diary.findEntryById(2).getId()
        );
    }

    @Test
    public void testThatLockedDiaryCannotCreateEntry() {
        Diary diary = new Diary("David", "David@221");

        diary.lockDiary();

        Assertions.assertThrows(IllegalStateException.class, () -> {
            diary.createEntry("Java", "Learning OOP");
        });
    }

    @Test
    public void testThatLockedDiaryCannotDeleteEntry() {
        Diary diary = new Diary("David", "David@221");

        diary.createEntry("Java", "Learning OOP");
        diary.lockDiary();

        Assertions.assertThrows(IllegalStateException.class, () -> {
            diary.deleteEntry(1);
        });
    }

    @Test
    public void testThatLockedDiaryCannotUpdateEntry() {
        Diary diary = new Diary("David", "David@221");

        diary.createEntry("Java", "Learning OOP");
        diary.lockDiary();

        Assertions.assertThrows(IllegalStateException.class, () -> {
            diary.updateEntry(1, "Python", "Learning Python");
        });
    }

    @Test
    public void testThatDiaryCannotDeleteEntry_WhenEntryDoesNotExist() {
        Diary diary = new Diary("David", "David@221");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            diary.deleteEntry(10);
        });
    }

    @Test
    public void testThatDiaryCannotUpdateEntry_WhenEntryDoesNotExist() {
        Diary diary = new Diary("David", "David@221");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            diary.updateEntry(10, "Java", "Learning OOP");
        });
    }

    @Test
    public void testThatDiaryCannotBeCreated_WithEmptyUsername() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Diary("", "David@221");
        });
    }

    @Test
    public void testThatDiaryCannotBeCreated_WithEmptyPassword() {
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            new Diary("David", "");
        });
    }
}
