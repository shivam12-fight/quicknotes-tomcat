package com.shivam.quicknotes.store;

import com.shivam.quicknotes.model.Note;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class NoteStore {
    public static final int MAX_NOTE_LENGTH = 500;

    private final Map<String, Note> notes = new LinkedHashMap<>();

    public synchronized Note addNote(String text) {
        String normalizedText = text == null ? "" : text.trim();
        if (normalizedText.isEmpty() || normalizedText.length() > MAX_NOTE_LENGTH) {
            throw new IllegalArgumentException("Note text must contain 1 to "
                    + MAX_NOTE_LENGTH + " characters.");
        }

        Note note = new Note(UUID.randomUUID().toString(), normalizedText);
        notes.put(note.getId(), note);
        return note;
    }

    public synchronized List<Note> getNotes() {
        return Collections.unmodifiableList(new ArrayList<>(notes.values()));
    }

    public synchronized boolean deleteNote(String id) {
        return id != null && notes.remove(id) != null;
    }
}