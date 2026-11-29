package tp2.ex2;

public class RapportCSV implements Rapport {

    public void generer() {
        System.out.println("Génération du rapport CSV...");
    }

    public void enregistrer(String chemin) {
        System.out.println("Enregistrement du rapport CSV dans : " + chemin);
    }
}
