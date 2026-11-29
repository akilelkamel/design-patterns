package tp2.ex2;

public class RapportHTML implements Rapport {

    public void generer() {
        System.out.println("Génération du rapport HTML...");
    }

    public void enregistrer(String chemin) {
        System.out.println("Enregistrement du rapport HTML dans : " + chemin);
    }
}
