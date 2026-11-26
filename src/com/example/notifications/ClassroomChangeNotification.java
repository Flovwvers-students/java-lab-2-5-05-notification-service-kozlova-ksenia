package com.example.notifications;

public class ClassroomChangeNotification extends Notification {
    private final String roomNumber;

    public ClassroomChangeNotification(String roomNumber) {
        super("Пара перенесена");
        this.roomNumber = roomNumber;
    }

    @Override
    protected String formatBody() {
        return "в аудиторию " + roomNumber;
    }
}