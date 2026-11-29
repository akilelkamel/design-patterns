package tp2.ex2;

public class Main {

    public static void main(String[] args) {
        GestionnaireRapport gestionnaire;

        // Génération et enregistrement d'un rapport PDF
        gestionnaire = new GestionnairePDF();
        gestionnaire.traiterRapport("rapport.pdf");

        System.out.println("-------------------------");

        // Génération et enregistrement d'un rapport HTML
        gestionnaire = new GestionnaireHTML();
        gestionnaire.traiterRapport("rapport.html");

        System.out.println("-------------------------");

        // Génération et enregistrement d'un rapport CSV
        gestionnaire = new GestionnaireCSV();
        gestionnaire.traiterRapport("rapport.csv");

        System.out.println("-------------------------");

        // Génération et enregistrement d'un rapport JSON
        gestionnaire = new GestionnaireJSON();
        gestionnaire.traiterRapport("rapport.json");
    }
}
