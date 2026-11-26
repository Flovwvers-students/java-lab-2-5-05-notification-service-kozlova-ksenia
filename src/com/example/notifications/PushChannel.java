package com.example.notifications;

public class PushChannel implements NotificationChannel {
    @Override
    public String id() {
        return "push";
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String id = user.getId();
        if (id == null || id.isBlank()) {
            throw new NotificationDeliveryException("у пользователя " + user.getName() + " нет push-ID");
        }
        System.out.printf("[PUSH] %s (id=%s): %s%n", user.getName(), id, message);
    }
}