public class MySet {

    private int[] elements = new int[10];
    private int size = 0;

    public boolean add(int element) {

        if (contains(element)) {
            return false;
        }

        if (size == elements.length) {
            throw new IllegalStateException("Set is full");
        }
        elements[size] = element;
        size++;

        return true;
    }

    public boolean contains(int element) {

        for (int index = 0; index < size; index++) {
            if (elements[index] == element) {
                return true;
            }
        }
        return false;
    }

    public boolean remove(int element) {

        for (int index = 0; index < size; index++) {

            if (elements[index] == element) {

                for (int count = index; count < size - 1; count++) {
                    elements[count] = elements[count + 1];
                }
                size--;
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

    public void printSet() {

        for (int index = 0; index < size; index++) {
            System.out.print(elements[index] + " ");
        }
        System.out.println();
    }
}