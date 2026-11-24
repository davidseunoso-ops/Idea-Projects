import java.util.ArrayList;
import java.util.EmptyStackException;

public class Stack {
    ArrayList<Integer> numbers = new ArrayList<>();
    int size = 0;

    public int push(int number) {
        numbers.add(number);
        size++;
        return number;
    }

    public int pop() {
        if (size == 0) {
            throw new EmptyStackException();
        }
        int number = numbers.getLast();
        numbers.remove(size - 1);
        size--;
        return number;
    }

    public int peek() {
        if (size == 0) {
            throw new EmptyStackException();
        }
        return numbers.getLast();
    }

    public boolean empty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public int search(int number) {
        for (int index = numbers.size() - 1; index >= 0; index--) {
            if (numbers.get(index) == number) {
                return numbers.size() - index;
            }
        }
        return -1;
    }
}
