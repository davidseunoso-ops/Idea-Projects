import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class NodeTest {

    @Test
    public void testThatNodeCanBeCreated() {
        Node node = new Node(10);

        Assertions.assertEquals(10, node.data);
    }

    @Test
    public void testThatPreviousIsNullWhenNodeIsCreated() {
        Node node = new Node(10);

        Assertions.assertNull(node.previous);
    }

    @Test
    public void testThatNextIsNullWhenNodeIsCreated() {
        Node node = new Node(10);

        Assertions.assertNull(node.next);
    }

    @Test
    public void testThatNodeCanPointToPreviousNode() {
        Node first = new Node(10);
        Node second = new Node(20);

        second.previous = first;
        Assertions.assertSame(first, second.previous);
    }

    @Test
    public void testThatThreeNodesCanBeConnected() {
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        first.next = second;
        second.previous = first;

        second.next = third;
        third.previous = second;

        Assertions.assertSame(second, first.next);
        Assertions.assertSame(first, second.previous);
        Assertions.assertSame(third, second.next);
        Assertions.assertSame(second, third.previous);
    }
}