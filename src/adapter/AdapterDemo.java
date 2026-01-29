package adapter;

public class AdapterDemo {

    public static void main(String[] args) {
        LegacyPaymentGateway legacyGateway = new LegacyPaymentGateway();
        PaymentProcessor processor = new PaymentAdapter(legacyGateway);
        System.out.println("Payment system available: " + processor.isAvailable());
    }
}
