package tp2.ex1;

public class Main {
    public static void main(String[] args) {
        NotificationCreator c;
        c = new EmailCreator();
        c.notifier("client@example.com", "Commande confirmée.");
        c = new SMSCreator();
        c.notifier("+216 20 123 456", "Commande en livraison.");
        c = new PushCreator();
        c.notifier("Utilisateur#125", "Nouvelle offre disponible.");

    }
}
