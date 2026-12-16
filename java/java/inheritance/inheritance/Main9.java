package inheritance;


class Notification {
    void send() {
        System.out.println("Sending Notification");
    }
}

class Email extends Notification {
    void send() {
        System.out.println("Sending Email Notification");
    }
}

class SMS extends Notification {
    void send() {
        System.out.println("Sending SMS Notification");
    }
}

class PushNotification extends Notification {
    void send() {
        System.out.println("Sending Push Notification");
    }
}

public class Main9 {
    public static void main(String[] args) {
        Notification n;

        n = new Email();
        n.send();

        n = new SMS();
        n.send();

        n = new PushNotification();
        n.send();
    }
}
