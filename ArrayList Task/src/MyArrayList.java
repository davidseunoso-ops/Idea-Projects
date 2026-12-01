public class MyArrayList {

    private int[] elements = new int[5];
    private int size = 0;

    public void add(int element) {
        if (size == elements.length) {
            increaseCapacity();
        }

        elements[size] = element;
        size++;
    }

    private void increaseCapacity() {
        int[] newElements = new int[elements.length * 2];

        for (int i = 0; i < size; i++) {
            newElements[i] = elements[i];
        }

        elements = newElements;
    }

    public void add(int index, int element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }

        if (size == elements.length) {
            increaseCapacity();
        }

        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }

        elements[index] = element;
        size++;
    }

    public int get(int index) {
        checkIndex(index);

        return elements[index];
    }

    public int set(int index, int element) {
        checkIndex(index);

        int oldElement = elements[index];
        elements[index] = element;

        return oldElement;
    }

    public int remove(int index) {
        checkIndex(index);

        int removedElement = elements[index];

        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        size--;
        return removedElement;
    }

    public boolean contains(int element) {
        for (int i = 0; i < size; i++) {
            if (elements[i] == element) {
                return true;
            }
        }

        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        size = 0;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
    }

    public void printList() {
        for (int i = 0; i < size; i++) {
            System.out.print(elements[i] + " ");
        }

        System.out.println();
    }
}