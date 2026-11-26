package com.example.notifications;

import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        User anna = new User(
                "u-anna", "Анна",
                "anna@example.com",
                null,
                Set.of("email", "sms"));

        User boris = new User(
                "u-boris", "Борис",
                "boris@example.com",
                "+7-900-000-00-00",
                Set.of("sms", "push"));

        List<User> users = List.of(anna, boris);
        NotificationService service = new NotificationService();

        System.out.println("=== Перенос пары ===");
        Notification classroomChange = new ClassroomChangeNotification("304");
        service.broadcast(users, classroomChange,
                List.of(new EmailChannel(), new SmsChannel()));

        System.out.println();
        System.out.println("=== Напоминание о дедлайне ===");
        Notification deadline = new DeadlineReminderNotification("лабораторная № 5", "13 ноября");
        service.broadcast(users, deadline,
                List.of(new EmailChannel(), new SmsChannel(), new PushChannel()));
    }
}