package com.shivam.quicknotes.model;

public final class Note {
    private final String id;
    private final String text;

    public Note(String id, String text) {
        this.id = id;
        this.text = text;
    }

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }
}