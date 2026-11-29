package tp2.ex2;

public class RapportPDF implements Rapport {

    @Override
    public void generer() {
        System.out.println("Génération du rapport PDF...");
    }

    @Override
    public void enregistrer(String chemin) {
        System.out.println("Enregistrement du rapport PDF dans : " + chemin);
    }
}
