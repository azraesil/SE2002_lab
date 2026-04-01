interface MessageService {
    void send(String msg);
}

class GmailService implements MessageService {
    public void send(String msg) {
        System.out.println("Gmail: " + msg);
    }
}

class OutlookService implements MessageService {
    public void send(String msg) {
        System.out.println("Outlook: " + msg);
    }
}

class NotificationApp {
    private final MessageService service;

    public NotificationApp(MessageService service) {
        this.service = service;
    }

    public void notify(String message) {
        service.send(message);
    }
}