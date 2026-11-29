package tp2.ex2;

public class GestionnaireJSON extends GestionnaireRapport {

    protected Rapport creerRapport() {
        return new RapportJSON();
    }
}
