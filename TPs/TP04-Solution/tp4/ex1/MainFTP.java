package tp4.ex1;

public class MainFTP {

    public static void main(String[] args) {
        // Ancien client : aucune modification de son contrat.
        ISimpleFTP ancienClient = new ComplexFTPAdapter(new ComplexFTP());
        ancienClient.connectToServer();
        ancienClient.sendSingleMessage("Bonjour");

        // Nouveau client : accès direct aux fonctionnalités de la nouvelle API.
        IComplexFTP nouveauClient = new ComplexFTP();
        nouveauClient.connect();
        nouveauClient.sendMessages(new String[]{"Salut", "Bienvenue"});
        System.out.println("Répertoires :\n" + nouveauClient.getDirectoryList());

        // Les deux approches peuvent coexister.
        ISimpleFTP ancienServiceConserve = new SimpleFTP();
        ancienServiceConserve.connectToServer();
        ancienServiceConserve.sendSingleMessage("Message via l'ancien service");
    }
}
