import java.util.ArrayList;
import java.util.List;

public class Diary {
    private List<Entry> entries = new ArrayList<>();
    private String username;
    private String password;
    private boolean isLocked;


    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.isLocked = false;
    }

    public String getUsername() {
        return username;
    }

    public boolean isLocked() {
        return isLocked;
    }

    public void unlockDiary(String password) {
        if (this.password.equals(password)) {
            isLocked = false;
        }
    }

    public void lockDiary() {
        isLocked = true;
    }

    public void createEntry(String title, String body) {
        if (!isLocked) {
            int nextEntryId = 1;
            Entry entry = new Entry(nextEntryId, title, body);
            entries.add(entry);
            nextEntryId++;
        }
    }

    public void deleteEntry(int id) {
        if (!isLocked) {
            Entry entry = findEntryById(id);

            if (entry != null) {
                entries.remove(entry);
            }
        }
    }

    public Entry findEntryById(int id) {
        for (Entry entry : entries) {
            if (entry.getId() == id) {
                return entry;
            }
        }
        return null;
    }

    public void updateEntry(int id, String title, String body) {
        if (!isLocked) {
            Entry entry = findEntryById(id);

            if (entry != null) {
                entry.update(title, body);
            }
        }
    }

    public int getNumberOfEntries() {
        return entries.size();
    }
}