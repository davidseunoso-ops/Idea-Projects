import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.EmptyStackException;

public class StackTest {

    @Test
    public void testThatStackIsEmptyWhenCreated() {
        Stack stack = new Stack();
        Assertions.assertEquals(0, stack.size());
        Assertions.assertTrue(stack.empty());
    }

    @Test
    public void testThatAnElementCanBePushedIntoTheStack() {
        Stack stack = new Stack();

        stack.push(10);

        Assertions.assertEquals(10, stack.numbers.get(0));
    }

    @Test
    public void testThatPushReturnsTheElement() {
        Stack stack = new Stack();

        int number = stack.push(10);

        Assertions.assertEquals(10, number);
    }

    @Test
    public void testThatPushIncreasesTheSize() {
        Stack stack = new Stack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        Assertions.assertEquals(3, stack.size());
    }

    @Test
    public void testThatPopRemovesTheTopElement() {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        int number = stack.pop();

        Assertions.assertEquals(30, number);
        Assertions.assertEquals(2, stack.size());
        Assertions.assertEquals(20, stack.numbers.get(1));
    }

    @Test
    public void testThatPopThrowsExceptionWhenStackIsEmpty() {
        Stack stack = new Stack();

        Assertions.assertThrows(EmptyStackException.class, () -> stack.pop());
    }

    @Test
    public void testThatPeekReturnsTheTopElement() {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        Assertions.assertEquals(30, stack.peek());
    }

    @Test
    public void testThatPeekDoesNotRemoveTheTopElement() {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.peek();

        Assertions.assertEquals(3, stack.size());
        Assertions.assertEquals(30, stack.numbers.get(2));
    }

    @Test
    public void testThatPeekThrowsExceptionWhenStackIsEmpty() {
        Stack stack = new Stack();

        Assertions.assertThrows(EmptyStackException.class, () -> stack.peek());
    }

    @Test
    public void testThatEmptyReturnsTrueWhenStackIsEmpty() {
        Stack stack = new Stack();

        Assertions.assertTrue(stack.empty());
    }

    @Test
    public void testThatEmptyReturnsFalseWhenStackContainsElements() {
        Stack stack = new Stack();
        stack.push(10);

        Assertions.assertFalse(stack.empty());
    }

    @Test
    public void testThatSizeReturnsTheNumberOfElements() {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        Assertions.assertEquals(3, stack.size());
    }

    @Test
    public void testThatSearchFindsAnElement() {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        Assertions.assertEquals(2, stack.search(20));
    }

    @Test
    public void testThatSearchReturnsOneForTheTopElement() {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);


        Assertions.assertEquals(1, stack.search(30));
    }

    @Test
    public void testThatSearchReturnsMinusOneWhenElementDoesNotExist() {
        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        Assertions.assertEquals(-1, stack.search(50));
    }
}
