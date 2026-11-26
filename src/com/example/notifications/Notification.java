package com.example.notifications;

public abstract class Notification {
    private final String title;

    protected Notification(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    protected abstract String formatBody();

    public String format() {
        return title + " " + formatBody();
    }
}