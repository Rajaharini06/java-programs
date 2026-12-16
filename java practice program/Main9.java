
class Notification {
    String recipient, message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String r, String m, String s, boolean a) {
        super(r, m);
        subject = s;
        attachment = a;
    }

    EmailNotification(EmailNotification e) {
        this(e.recipient, e.message, e.subject, e.attachment);
    }

    void send() {
        System.out.println("Email to: " + recipient);
        System.out.println("Subject: " + subject);
        System.out.println("Message: " + message);
    }
}

class SMSNotification extends Notification {
    String phone;
    int limit;

    SMSNotification(String r, String m, String phone, int limit) {
        super(r, m);
        this.phone = phone;
        this.limit = limit;
    }

    SMSNotification(SMSNotification s) {
        this(s.recipient, s.message, s.phone, s.limit);
    }

    void send() {
        String msg = message;
        if (msg.length() > limit)
            msg = msg.substring(0, limit);

        System.out.println("SMS to: " + phone);
        System.out.println("Message: " + msg);
    }
}

class PushNotification extends Notification {
    String deviceId, priority;

    PushNotification(String r, String m, String d, String p) {
        super(r, m);
        deviceId = d;
        priority = p;
    }

    PushNotification(PushNotification p) {
        this(p.recipient, p.message, p.deviceId, p.priority);
    }

    void send() {
        System.out.println("Push to: " + deviceId);
        System.out.println("Priority: " + priority);
        System.out.println("Message: " + message);
    }
}

public class Main9  {
    public static void main(String[] args) {

        EmailNotification e = new EmailNotification(
            "Arun", "Hello! Welcome to our service.", "Welcome", true);

        SMSNotification s = new SMSNotification(
            "Arun", "Hello! Welcome to our service.", "9876543210", 10);

        PushNotification p = new PushNotification(
            "Arun", "Hello! Welcome to our service.", "DEV101", "High");

        EmailNotification eCopy = new EmailNotification(e);
        SMSNotification sCopy = new SMSNotification(s);
        PushNotification pCopy = new PushNotification(p);

        eCopy.send();
        sCopy.send();
        pCopy.send();
    }
}
