package com.example.notifications;

public class EmailChannel implements NotificationChannel {
    @Override
    public String id() {
        return "email";
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String email = user.getEmail();
        if (email == null || email.isBlank()) {
            throw new NotificationDeliveryException("у пользователя " + user.getName() + " нет email");
        }
        System.out.printf("[EMAIL] %s <%s>: %s%n", user.getName(), email, message);
    }
}