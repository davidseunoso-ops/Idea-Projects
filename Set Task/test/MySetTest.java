import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MySetTest {

    @Test
    public void testThatSetIsEmptyWhenCreated() {
        MySet set = new MySet();

        assertTrue(set.isEmpty());
    }

    @Test
    public void testThatElementCanBeAdded() {
        MySet set = new MySet();

        boolean result = set.add(10);

        assertTrue(result);
        assertEquals(1, set.size());
    }

    @Test
    public void testThatDuplicateElementsCannotBeAdded() {
        MySet set = new MySet();

        set.add(10);
        boolean result = set.add(10);

        assertFalse(result);
        assertEquals(1, set.size());
    }

    @Test
    public void testThatMultipleUniqueElementsCanBeAdded() {
        MySet set = new MySet();

        set.add(10);
        set.add(20);
        set.add(30);

        assertEquals(3, set.size());
    }

    @Test
    public void testThatSetCanCheckIfElementExists() {
        MySet set = new MySet();

        set.add(10);
        set.add(20);

        assertTrue(set.contains(10));
        assertFalse(set.contains(50));
    }

    @Test
    public void testThatElementCanBeRemoved() {
        MySet set = new MySet();

        set.add(10);
        set.add(20);
        set.add(30);

        boolean result = set.remove(20);

        assertTrue(result);
        assertFalse(set.contains(20));
        assertEquals(2, set.size());
    }

    @Test
    public void testThatRemoveReturnsFalseWhenElementDoesNotExist() {
        MySet set = new MySet();

        set.add(10);

        assertFalse(set.remove(50));
        assertEquals(1, set.size());
    }

    @Test
    public void testThatSetCanBeCleared() {
        MySet set = new MySet();

        set.add(10);
        set.add(20);

        set.clear();

        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
    }
}