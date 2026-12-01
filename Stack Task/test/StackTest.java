import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StackTest {

    @Test
    public void testThatStackIsEmptyWhenCreated() {
        Stack stack = new Stack();

        assertTrue(stack.isEmpty());
    }

    @Test
    public void testThatElementCanBeAddedToStack() {
        Stack stack = new Stack();

        stack.push(10);

        assertEquals(1, stack.size());
    }

    @Test
    public void testThatMultipleElementsCanBeAdded() {
        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        assertEquals(3, stack.size());
    }

    @Test
    public void testThatPopRemovesLastElement() {
        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        int removedElement = stack.pop();

        assertEquals(30, removedElement);
        assertEquals(2, stack.size());
    }

    @Test
    public void testThatPeekReturnsLastElement() {
        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);

        assertEquals(20, stack.peek());
        assertEquals(2, stack.size());
    }

    @Test
    public void testThatStackIsEmptyAfterRemovingAllElements() {
        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);

        stack.pop();
        stack.pop();

        assertTrue(stack.isEmpty());
    }

    @Test
    public void testThatPopThrowsExceptionWhenStackIsEmpty() {
        Stack stack = new Stack();

        assertThrows(IllegalStateException.class, () -> {
            stack.pop();
        });
    }

    @Test
    public void testThatPeekThrowsExceptionWhenStackIsEmpty() {
        Stack stack = new Stack();

        assertThrows(IllegalStateException.class, () -> {
            stack.peek();
        });
    }
}