package tp2.ex2;

public abstract class GestionnaireRapport {

    // Méthode fabrique
    protected abstract Rapport creerRapport();

    // Traitement commun à tous les formats
    public void traiterRapport(String chemin) {
        Rapport rapport = creerRapport();

        rapport.generer();
        rapport.enregistrer(chemin);
    }
}
