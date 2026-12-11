public class MyMap {

    private int[] keys = new int[10];
    private String[] values = new String[10];
    private int size = 0;

    // Add a key-value pair or update an existing key
    public void put(int key, String value) {

        for (int i = 0; i < size; i++) {

            if (keys[i] == key) {
                values[i] = value;
                return;
            }
        }

        if (size == keys.length) {
            throw new IllegalStateException("Map is full");
        }

        keys[size] = key;
        values[size] = value;
        size++;
    }

    // Retrieve a value using its key
    public String get(int key) {

        for (int i = 0; i < size; i++) {

            if (keys[i] == key) {
                return values[i];
            }
        }

        return null;
    }

    // Check whether a key exists
    public boolean containsKey(int key) {

        for (int i = 0; i < size; i++) {

            if (keys[i] == key) {
                return true;
            }
        }

        return false;
    }

    // Check whether a value exists
    public boolean containsValue(String value) {

        for (int i = 0; i < size; i++) {

            if (values[i].equals(value)) {
                return true;
            }
        }

        return false;
    }

    // Remove a key-value pair
    public String remove(int key) {

        for (int i = 0; i < size; i++) {

            if (keys[i] == key) {

                String removedValue = values[i];

                for (int j = i; j < size - 1; j++) {
                    keys[j] = keys[j + 1];
                    values[j] = values[j + 1];
                }

                size--;

                return removedValue;
            }
        }

        return null;
    }

    // Return number of key-value pairs
    public int size() {
        return size;
    }

    // Check whether Map is empty
    public boolean isEmpty() {
        return size == 0;
    }

    // Remove all key-value pairs
    public void clear() {
        size = 0;
    }

    // Print all key-value pairs
    public void printMap() {

        for (int i = 0; i < size; i++) {
            System.out.println(keys[i] + " = " + values[i]);
        }
    }
}