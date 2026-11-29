package tp2.ex1;

public class PushNotification implements Notification {

    @Override
    public void envoyer(String destinataire, String message) {
         System.out.println("Notification push envoyée à " + destinataire + " : " + message);
    }

}
