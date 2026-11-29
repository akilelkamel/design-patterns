package tp2.ex1;

public class EmailNotification implements Notification {

    @Override
    public void envoyer(String destinataire, String message) {
        System.out.println("E-mail envoyé à " + destinataire + " : " + message);
    }

}
