import java.util.ArrayList;

public class Queue {

    private ArrayList<Integer> numbers = new ArrayList<>();

    public void enqueue(int number) {
        numbers.add(number);
    }

    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        return numbers.remove(0);
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty");
        }

        return numbers.get(0);
    }

    public boolean isEmpty() {
        return numbers.isEmpty();
    }

    public int size() {
        return numbers.size();
    }
}