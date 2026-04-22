package aiproject.controller;

import java.util.List;
import java.util.concurrent.ExecutionException;
import aiproject.dao.NotesDao;
import aiproject.model.Note;

public class NotesController {
    private NotesDao ai_notesDao = new NotesDao();

    public void addNote(Note ai_note) {
        try {
            ai_notesDao.addData("notes", String.valueOf(System.currentTimeMillis()), ai_note);
        } catch (InterruptedException e) {
            e.printStackTrace();
        } catch (ExecutionException e) {
            e.printStackTrace();
        }
    }

    public List<Note> getAllNotesForUser(String ai_userName) {
        try {
            return ai_notesDao.getDataList("notes", ai_userName);
        } catch (ExecutionException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return List.of();
    }
}
