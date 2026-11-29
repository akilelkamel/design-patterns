package tp4.ex1;

public class ComplexFTP implements IComplexFTP {

    @Override
    public void sendMessages(String[] messages) {
        for (String message : messages) {
            System.out.println("Envoi FTP : " + message);
        }
    }

    @Override
    public void connect() {
        System.out.println("Connexion au serveur FTP (nouvelle bibliothèque).");
    }

    @Override
    public String getDirectoryList() {
        return "/documents\n/images\n/archives";
    }
}
