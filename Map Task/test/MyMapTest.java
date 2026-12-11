import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MyMapTest {

    @Test
    public void testThatMapIsEmptyWhenCreated() {
        MyMap map = new MyMap();

        assertTrue(map.isEmpty());
    }

    @Test
    public void testThatKeyValuePairCanBeAdded() {
        MyMap map = new MyMap();

        map.put(101, "David");

        assertEquals(1, map.size());
    }

    @Test
    public void testThatValueCanBeRetrievedUsingKey() {
        MyMap map = new MyMap();

        map.put(101, "David");
        map.put(102, "John");

        assertEquals("David", map.get(101));
        assertEquals("John", map.get(102));
    }

    @Test
    public void testThatExistingKeyCanBeUpdated() {
        MyMap map = new MyMap();

        map.put(101, "David");
        map.put(101, "Oluwaseun");

        assertEquals("Oluwaseun", map.get(101));
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMultipleKeyValuePairsCanBeAdded() {
        MyMap map = new MyMap();

        map.put(101, "David");
        map.put(102, "John");
        map.put(103, "Mary");

        assertEquals(3, map.size());
    }

    @Test
    public void testThatMapCanCheckIfKeyExists() {
        MyMap map = new MyMap();

        map.put(101, "David");

        assertTrue(map.containsKey(101));
        assertFalse(map.containsKey(105));
    }

    @Test
    public void testThatMapCanCheckIfValueExists() {
        MyMap map = new MyMap();

        map.put(101, "David");
        map.put(102, "John");

        assertTrue(map.containsValue("David"));
        assertFalse(map.containsValue("Mary"));
    }

    @Test
    public void testThatKeyValuePairCanBeRemoved() {
        MyMap map = new MyMap();

        map.put(101, "David");
        map.put(102, "John");

        String removedValue = map.remove(101);

        assertEquals("David", removedValue);
        assertFalse(map.containsKey(101));
        assertEquals(1, map.size());
    }

    @Test
    public void testThatRemoveReturnsNullWhenKeyDoesNotExist() {
        MyMap map = new MyMap();

        map.put(101, "David");

        assertNull(map.remove(105));
        assertEquals(1, map.size());
    }

    @Test
    public void testThatMapCanReturnNullForNonExistingKey() {
        MyMap map = new MyMap();

        map.put(101, "David");

        assertNull(map.get(105));
    }

    @Test
    public void testThatDifferentKeysCanHaveSameValues() {
        MyMap map = new MyMap();

        map.put(101, "David");
        map.put(102, "David");

        assertEquals("David", map.get(101));
        assertEquals("David", map.get(102));
        assertEquals(2, map.size());
    }

    @Test
    public void testThatMapCanBeCleared() {
        MyMap map = new MyMap();

        map.put(101, "David");
        map.put(102, "John");

        map.clear();

        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
    }
}