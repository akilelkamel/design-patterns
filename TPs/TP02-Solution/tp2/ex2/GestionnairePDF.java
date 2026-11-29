package tp2.ex2;

public class GestionnairePDF extends GestionnaireRapport {

    protected Rapport creerRapport() {
        return new RapportPDF();
    }
}
