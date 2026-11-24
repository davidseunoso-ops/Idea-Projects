import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import java.util.NoSuchElementException;

public class QueueTest {

    @Test
    public void testThatQueueIsEmptyWhenCreated() {
        Queue queue = new Queue();

        Assertions.assertEquals(0, queue.size);
        Assertions.assertTrue(queue.numbers.isEmpty());

    }
    @Test
    public void testThatQueueCanAddAnElement() {
        Queue queue = new Queue();

        queue.add(10);
        Assertions.assertEquals(10, queue.numbers.getFirst());
    }

    @Test
    public void testThatAddIncreasesSize() {
        Queue queue = new Queue();

        queue.add(10);
        Assertions.assertEquals(1, queue.size);
    }

    @Test
    public void testThatOfferAddsAnElement() {
        Queue queue = new Queue();

        queue.offer(20);
        Assertions.assertEquals(20, queue.numbers.getFirst());
    }

    @Test
    public void testThatOfferIncreasesSize() {
        Queue queue = new Queue();

        queue.offer(20);
        Assertions.assertEquals(1, queue.size);
    }

    @Test
    public void testThatOfferReturnsTrue() {
        Queue queue = new Queue();

        boolean result = queue.offer(30);
        Assertions.assertTrue(result);
    }

    @Test
    public void testThatRemoveCanRemoveFirstElement() {
        Queue queue = new Queue();
        queue.add(10);
        queue.add(20);
        queue.add(30);

        int number = queue.remove();

        Assertions.assertEquals(10, number);
        Assertions.assertEquals(2, queue.size);
        Assertions.assertEquals(20, queue.numbers.getFirst());
    }

    @Test
    public void testThatRemoveThrowsExceptionWhenQueueIsEmpty() {
        Queue queue = new Queue();

        Assertions.assertThrows(NoSuchElementException.class, () -> queue.remove());
    }

    @Test
    public void testThatElementReturnsTheFirstElement() {
        Queue queue = new Queue();
        queue.add(10);
        queue.add(20);
        queue.add(30);

        Assertions.assertEquals(10, queue.element());
    }

    @Test
    public void testThatElementThrowsExceptionWhenQueueIsEmpty() {
        Queue queue = new Queue();

        Assertions.assertThrows(NoSuchElementException.class, () -> queue.element());
    }
}
