import java.util.ArrayList;
import java.util.List;

public class Diaries {

    private List<Diary> diaryList = new ArrayList<>();

    public void add(String username, String password) {

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }

        if (password == null || password.isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }

        if (findByUsername(username) != null) {
            throw new IllegalArgumentException("Username already exists.");
        }

        Diary diary = new Diary(username, password);
        diaryList.add(diary);
    }

    public Diary findByUsername(String username) {

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty.");
        }

        for (Diary diary : diaryList) {
            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }

        return null;
    }

    public void delete(String username, String password) {

        Diary diary = findByUsername(username);

        if (diary == null) {
            throw new IllegalArgumentException("Diary does not exist.");
        }

        diary.unlockDiary(password);
        diaryList.remove(diary);
    }

    public int getNumberOfDiaries() {
        return diaryList.size();
    }
}
