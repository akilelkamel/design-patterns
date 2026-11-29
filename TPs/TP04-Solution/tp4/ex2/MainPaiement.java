package tp4.ex2;

public class MainPaiement {

    // Le code client ne dépend que de l'interface Target.
    static void traiterPaiement(ServicePaiement service, double montant, String reference) {
        service.payer(montant);
        boolean confirme = service.verifierPaiement(reference);
        System.out.println("Paiement confirmé : " + confirme);
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
        ServicePaiement paiementA = new PayFastAdapter(new PayFast());
        ServicePaiement paiementB = new QuickPayAdapter(new QuickPay());
        ServicePaiement paiementC = new FastMoneyAdapter(new FastMoney());

        traiterPaiement(paiementA, 125.50, "PF-1001");
        traiterPaiement(paiementB, 89.90, "QP-2002");
        traiterPaiement(paiementC, 42.75, "3003");
    }
}
