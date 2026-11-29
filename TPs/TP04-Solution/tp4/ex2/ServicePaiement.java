package tp4.ex2;

public interface ServicePaiement {

    public void payer(double montant);

    public boolean verifierPaiement(String reference);
}
