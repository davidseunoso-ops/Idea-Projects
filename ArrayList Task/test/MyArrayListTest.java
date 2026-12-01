import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyArrayListTest {

    @Test
    public void testThatArrayListIsEmptyWhenCreated() {
        MyArrayList list = new MyArrayList();

        assertTrue(list.isEmpty());
    }

    @Test
    public void testThatElementCanBeAdded() {
        MyArrayList list = new MyArrayList();

        list.add(10);

        assertEquals(1, list.size());
    }

    @Test
    public void testThatMultipleElementsCanBeAdded() {
        MyArrayList list = new MyArrayList();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
    }

    @Test
    public void testThatElementCanBeRetrieved() {
        MyArrayList list = new MyArrayList();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(20, list.get(1));
    }

    @Test
    public void testThatElementCanBeReplaced() {
        MyArrayList list = new MyArrayList();

        list.add(10);
        list.add(20);
        list.add(30);

        int oldElement = list.set(1, 50);

        assertEquals(20, oldElement);
        assertEquals(50, list.get(1));
    }

    @Test
    public void testThatElementCanBeAddedAtSpecificIndex() {
        MyArrayList list = new MyArrayList();

        list.add(10);
        list.add(20);
        list.add(30);

        list.add(1, 15);

        assertEquals(4, list.size());
        assertEquals(15, list.get(1));
        assertEquals(20, list.get(2));
    }

    @Test
    public void testThatElementCanBeRemoved() {
        MyArrayList list = new MyArrayList();

        list.add(10);
        list.add(20);
        list.add(30);

        int removedElement = list.remove(1);

        assertEquals(20, removedElement);
        assertEquals(2, list.size());
        assertEquals(30, list.get(1));
    }

    @Test
    public void testThatContainsReturnsTrueWhenElementExists() {
        MyArrayList list = new MyArrayList();

        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.contains(20));
    }

    @Test
    public void testThatContainsReturnsFalseWhenElementDoesNotExist() {
        MyArrayList list = new MyArrayList();

        list.add(10);
        list.add(20);

        assertFalse(list.contains(50));
    }

    @Test
    public void testThatArrayListCanBeCleared() {
        MyArrayList list = new MyArrayList();

        list.add(10);
        list.add(20);
        list.add(30);

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    public void testThatCapacityIncreasesWhenArrayIsFull() {
        MyArrayList list = new MyArrayList();

        for (int i = 1; i <= 6; i++) {
            list.add(i);
        }

        assertEquals(6, list.size());
        assertEquals(6, list.get(5));
    }

    @Test
    public void testThatGetThrowsExceptionForInvalidIndex() {
        MyArrayList list = new MyArrayList();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.get(5);
        });
    }

    @Test
    public void testThatRemoveThrowsExceptionForInvalidIndex() {
        MyArrayList list = new MyArrayList();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.remove(5);
        });
    }

    @Test
    public void testThatElementsCanBeAddedAtTheBeginning() {
        MyArrayList list = new MyArrayList();

        list.add(10);
        list.add(20);

        list.add(0, 5);

        assertEquals(5, list.get(0));
        assertEquals(10, list.get(1));
        assertEquals(3, list.size());
    }
}