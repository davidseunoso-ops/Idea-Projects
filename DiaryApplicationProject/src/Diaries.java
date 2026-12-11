import java.util.ArrayList;
import java.util.List;

public class Diaries {
    private List<Diary> diaryList = new ArrayList<>();

    public void add(String username, String password) {
        if (findByUsername(username) == null) {
            Diary diary = new Diary(username, password);
            diaryList.add(diary);
        }
    }

    public Diary findByUsername(String username) {
        for (Diary diary : diaryList) {
            if (diary.getUsername().equals(username)) {
                return diary;
            }
        }
        return null;
    }

    public void delete(String username, String password) {
        Diary diary = findByUsername(username);

        if (diary != null) {
            diary.unlockDiary(password);

            if (!diary.isLocked() && diary.getUsername().equals(username)) {
                diaryList.remove(diary);
            }
        }
    }

    public int getNumberOfDiaries() {
        return diaryList.size();
    }
}