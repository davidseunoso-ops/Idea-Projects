import java.util.ArrayList;
import java.util.NoSuchElementException;

public class Queue {
        ArrayList<Integer> numbers = new ArrayList<>();
        int size = 0;

        public void add(int number) {
            numbers.add(number);
            size++;
        }

        public boolean offer(int number) {
            numbers.add(number);
            size++;
            return true;
        }

        public int remove() {
            if (size == 0) {
                throw new NoSuchElementException();
            }
            int number = numbers.getFirst();
            numbers.removeFirst();
            size--;
            return number;
        }

        public int element() {
            if (size == 0) {
                throw new NoSuchElementException();
            }
            return numbers.getFirst();
        }
    }

