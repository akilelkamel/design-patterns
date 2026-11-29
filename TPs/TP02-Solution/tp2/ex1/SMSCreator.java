package tp2.ex1;

public class SMSCreator extends NotificationCreator {

    @Override
    public Notification creerNotification() {
        return new SMSNotification();
    }
}
