package com.example.notifications;

import java.util.List;

public class NotificationService {

    public void broadcast(List<User> users,
                          Notification notification,
                          List<NotificationChannel> channels) {

        String message = notification.format();

        for (User user : users) {
            for (NotificationChannel channel : channels) {
                String channelId = channel.id();

                if (!user.isNotificationEnabled(channelId)) {
                    System.out.printf("Пропущено: [%s] для %s (канал отключён)%n", channelId, user.getName());
                    continue;
                }

                try {
                    channel.send(user, message);
                } catch (NotificationDeliveryException deliveryError) {
                    System.out.printf("Ошибка доставки: [%s] для %s — %s%n", channelId, user.getName(), deliveryError.getMessage());
                }
            }
        }
    }
}