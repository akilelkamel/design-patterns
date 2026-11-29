package tp4.ex2;

public class FastMoney {

    public void debit(long montantEnMillimes) {
        System.out.println("Débit FastMoney : " + montantEnMillimes + " millimes");
    }

    public boolean estRegle(long codeOperation) {
        System.out.println("Contrôle FastMoney : " + codeOperation);
        return true;
    }
}
