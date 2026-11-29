package tp4.ex1;

public class SimpleFTP implements ISimpleFTP {

    @Override
    public void sendSingleMessage(String message) {
        System.out.println("Ancien FTP : " + message);
    }

    @Override
    public void connectToServer() {
        System.out.println("Connexion au serveur FTP (ancienne bibliothèque).");
    }
}
