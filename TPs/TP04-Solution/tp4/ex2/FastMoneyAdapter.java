package tp4.ex2;

public class FastMoneyAdapter implements ServicePaiement {

    private final FastMoney adaptee;

    public FastMoneyAdapter(FastMoney adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public void payer(double montant) {
        // Hypothèse : montant exprimé en unité monétaire, conversion en millimes.
        long montantEnMillimes = Math.round(montant * 1000);
        adaptee.debit(montantEnMillimes);
    }

    @Override
    public boolean verifierPaiement(String reference) {
        // Hypothèse pédagogique : la référence contient un code numérique.
        try {
            long code = Long.parseLong(reference);
            return adaptee.estRegle(code);
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
