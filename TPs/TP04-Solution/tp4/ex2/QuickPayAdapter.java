package tp4.ex2;

public class QuickPayAdapter implements ServicePaiement {

    private final QuickPay adaptee;

    public QuickPayAdapter(QuickPay adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public void payer(double montant) {
        // L'API QuickPay attend une chaîne de caractères.
        adaptee.executePayment(Double.toString(montant));
    }

    @Override
    public boolean verifierPaiement(String reference) {
        return "SUCCESS".equals(adaptee.getPaymentStatus(reference));
    }
}
