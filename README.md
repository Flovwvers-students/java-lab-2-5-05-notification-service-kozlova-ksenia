# Сервис рассылки уведомлений

Рассылка Email / SMS / Push с учётом разрешений пользователя.

## Что реализовано
- Абстрактный `Notification` и его наследники (`ClassroomChangeNotification`, `DeadlineReminderNotification`).
- Класс `User` с проверкой разрешенных каналов.
- Каналы доставки (`EmailChannel`, `SmsChannel`, `PushChannel`) с обработкой проверяемого исключения `NotificationDeliveryException`.
- Сервис `NotificationService.broadcast`, который формирует текст один раз и обрабатывает ошибки доставки.