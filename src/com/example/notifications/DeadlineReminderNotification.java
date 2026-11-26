package com.example.notifications;

public class DeadlineReminderNotification extends Notification {
    private final String assignmentName;
    private final String dueDate;

    public DeadlineReminderNotification(String assignmentName, String dueDate) {
        super("Напоминание о сдаче");
        this.assignmentName = assignmentName;
        this.dueDate = dueDate;
    }

    @Override
    protected String formatBody() {
        return "«" + assignmentName + "» до " + dueDate;
    }
}