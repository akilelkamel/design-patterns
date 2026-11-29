package tp4.ex2;

public class PayFast {

    public void effectuerTransaction(double somme) {
        System.out.println("Transaction PayFast : " + somme);
    }

    public int consulterTransaction(String reference) {
        System.out.println("Vérification PayFast : " + reference);
        return 1; // 1 = confirmée ; 0 = non confirmée
    }
}
