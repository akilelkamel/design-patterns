package tp2.ex1;

public class SMSNotification implements Notification {

    @Override
    public void envoyer(String destinataire, String message) {
        System.out.println("SMS envoyé à " + destinataire + " : " + message);
    }

}
