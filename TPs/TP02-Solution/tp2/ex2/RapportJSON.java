package tp2.ex2;

public class RapportJSON implements Rapport {

    public void generer() {
        System.out.println("Génération du rapport JSON...");
    }

    public void enregistrer(String chemin) {
        System.out.println("Enregistrement du rapport JSON dans : " + chemin);
    }
}
