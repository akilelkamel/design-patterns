package tp4.ex2;

public class PayFastAdapter implements ServicePaiement {

    private final PayFast adaptee;

    public PayFastAdapter(PayFast adaptee) {
        this.adaptee = adaptee;
    }

    @Override
    public void payer(double montant) {
        adaptee.effectuerTransaction(montant);
    }

    @Override
    public boolean verifierPaiement(String reference) {
        return adaptee.consulterTransaction(reference) == 1;
    }
}
