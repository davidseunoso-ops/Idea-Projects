public class Node {
    int data;
    Node previous;
    Node next;

    public Node(int data) {
        this.data = data;
    }

    public void nodesConnection() {
        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);

        first.next = second;
        second.previous = first;

        second.next = third;
        third.previous = second;
    }
}
