package com.example.notifications;

public class SmsChannel implements NotificationChannel {
    @Override
    public String id() {
        return "sms";
    }

    @Override
    public void send(User user, String message) throws NotificationDeliveryException {
        String phone = user.getPhone();
        if (phone == null || phone.isBlank()) {
            throw new NotificationDeliveryException("у пользователя " + user.getName() + " нет телефона");
        }
        System.out.printf("[SMS] %s на номер %s: %s%n", user.getName(), phone, message);
    }
}