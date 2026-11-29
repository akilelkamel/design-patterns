package tp4.ex2;

public class QuickPay {

    public void executePayment(String amount) {
        System.out.println("Paiement QuickPay : " + amount);
    }

    public String getPaymentStatus(String transactionId) {
        System.out.println("Vérification QuickPay : " + transactionId);
        return "SUCCESS"; // ou "FAILED"
    }
}
