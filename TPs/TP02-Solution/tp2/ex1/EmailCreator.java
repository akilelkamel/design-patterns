package tp2.ex1;

public class EmailCreator extends NotificationCreator {

    @Override
    public Notification creerNotification() {
        return new EmailNotification();
    }
}
