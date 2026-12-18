
class Notification {
    public void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}


class EmailNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification: " + message);
    }
}


class SMSNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification: " + message);
    }
}

class PushNotification extends Notification {

    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification: " + message);
    }
}

public class Main3 {

    public static void sendAlert(Notification notification, String message) {
        notification.sendNotification(message);
    }

    public static void main(String[] args) {

        EmailNotification email = new EmailNotification();
        SMSNotification sms = new SMSNotification();
        PushNotification push = new PushNotification();

        System.out.println("EMPLOYEE NOTIFICATION SYSTEM");
        System.out.println("----------------------------");

        sendAlert(email, "Meeting at 10 AM");
        sendAlert(sms, "Your attendance has been recorded");
        sendAlert(push, "New company announcement");
    }
}
