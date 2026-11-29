package tp2.ex1;

public abstract class NotificationCreator {

    public abstract Notification creerNotification();
    
    public void notifier(String destinataire, String message){
        Notification n = creerNotification();
        n.envoyer(destinataire, message);
    }
}
