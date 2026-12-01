import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyLinkedListTest {

    @Test
    public void testThatLinkedListIsEmptyWhenCreated() {
        MyLinkedList list = new MyLinkedList();

        assertTrue(list.isEmpty());
    }

    @Test
    public void testThatElementCanBeAdded() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);

        assertEquals(1, list.size());
    }

    @Test
    public void testThatMultipleElementsCanBeAdded() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
    }

    @Test
    public void testThatElementCanBeAddedToBeginning() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);
        list.add(20);
        list.addFirst(5);

        assertEquals(5, list.get(0));
        assertEquals(3, list.size());
    }

    @Test
    public void testThatFirstElementCanBeRemoved() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        int removedElement = list.removeFirst();

        assertEquals(10, removedElement);
        assertEquals(20, list.get(0));
        assertEquals(2, list.size());
    }

    @Test
    public void testThatLastElementCanBeRemoved() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        int removedElement = list.removeLast();

        assertEquals(30, removedElement);
        assertEquals(2, list.size());
        assertEquals(20, list.get(1));
    }

    @Test
    public void testThatOnlyElementCanBeRemoved() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);

        int removedElement = list.removeLast();

        assertEquals(10, removedElement);
        assertTrue(list.isEmpty());
    }

    @Test
    public void testThatElementCanBeRetrievedUsingIndex() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(10, list.get(0));
        assertEquals(20, list.get(1));
        assertEquals(30, list.get(2));
    }

    @Test
    public void testThatContainsReturnsTrueWhenElementExists() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        assertTrue(list.contains(20));
    }

    @Test
    public void testThatContainsReturnsFalseWhenElementDoesNotExist() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);
        list.add(20);

        assertFalse(list.contains(50));
    }

    @Test
    public void testThatListCanBeCleared() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);

        list.clear();

        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
    }

    @Test
    public void testThatRemoveFirstThrowsExceptionWhenListIsEmpty() {
        MyLinkedList list = new MyLinkedList();

        assertThrows(IllegalStateException.class, () -> {
            list.removeFirst();
        });
    }

    @Test
    public void testThatRemoveLastThrowsExceptionWhenListIsEmpty() {
        MyLinkedList list = new MyLinkedList();

        assertThrows(IllegalStateException.class, () -> {
            list.removeLast();
        });
    }

    @Test
    public void testThatGetThrowsExceptionForInvalidIndex() {
        MyLinkedList list = new MyLinkedList();

        list.add(10);

        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.get(5);
        });
    }
}