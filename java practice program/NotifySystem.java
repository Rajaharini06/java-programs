
class BaseNotify {

    protected void sendNotification(String message) {
        System.out.println("General Notification: " + message);
    }
}

class EmailNotify extends BaseNotify {

    @Override
    public void sendNotification(String message) {
        System.out.println("Email: " + message);
    }
}

class SMSNotify extends BaseNotify {

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS: " + message);
    }
}

class PushNotify extends BaseNotify {

    @Override
    public void sendNotification(String message) {
        System.out.println("Push: " + message);
    }
}

public class NotifySystem {

    static void send(BaseNotify n, String message) {
        n.sendNotification(message);
    }

    public static void main(String[] args) {

        BaseNotify n;

        n = new EmailNotify();
        send(n, "Welcome");

        n = new SMSNotify();
        send(n, "Meeting at 10 AM");

        n = new PushNotify();
        send(n, "New update available");
    }
}
