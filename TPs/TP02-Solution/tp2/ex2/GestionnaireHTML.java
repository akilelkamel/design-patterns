package tp2.ex2;

public class GestionnaireHTML extends GestionnaireRapport {

    protected Rapport creerRapport() {
        return new RapportHTML();
    }
}
