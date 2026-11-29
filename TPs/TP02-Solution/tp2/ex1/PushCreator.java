package tp2.ex1;

public class PushCreator extends NotificationCreator {

    @Override
    public Notification creerNotification() {
        return new PushNotification();
    }
}
