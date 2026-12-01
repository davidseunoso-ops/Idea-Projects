import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class QueueTest {

    @Test
    public void testThatQueueIsEmptyWhenCreated() {
        Queue queue = new Queue();

        assertTrue(queue.isEmpty());
    }

    @Test
    public void testThatElementCanBeAddedToQueue() {
        Queue queue = new Queue();

        queue.enqueue(10);

        assertEquals(1, queue.size());
    }

    @Test
    public void testThatMultipleElementsCanBeAdded() {
        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        assertEquals(3, queue.size());
    }

    @Test
    public void testThatDequeueRemovesFirstElement() {
        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        int removedElement = queue.dequeue();

        assertEquals(10, removedElement);
        assertEquals(2, queue.size());
    }

    @Test
    public void testThatPeekReturnsFirstElement() {
        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);

        assertEquals(10, queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    public void testThatQueueIsEmptyAfterRemovingAllElements() {
        Queue queue = new Queue();

        queue.enqueue(10);
        queue.enqueue(20);

        queue.dequeue();
        queue.dequeue();

        assertTrue(queue.isEmpty());
    }

    @Test
    public void testThatDequeueThrowsExceptionWhenQueueIsEmpty() {
        Queue queue = new Queue();

        assertThrows(IllegalStateException.class, () -> {
            queue.dequeue();
        });
    }

    @Test
    public void testThatPeekThrowsExceptionWhenQueueIsEmpty() {
        Queue queue = new Queue();

        assertThrows(IllegalStateException.class, () -> {
            queue.peek();
        });
    }
}