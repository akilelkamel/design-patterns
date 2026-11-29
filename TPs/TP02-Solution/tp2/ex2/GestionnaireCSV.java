package tp2.ex2;

public class GestionnaireCSV extends GestionnaireRapport {

    protected Rapport creerRapport() {
        return new RapportCSV();
    }
}
