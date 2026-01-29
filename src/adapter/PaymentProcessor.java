package adapter;

public interface PaymentProcessor {
    PaymentResult processPayment(String customerId, double amount, String currency);
    PaymentResult refund(String transactionId, double amount);
    boolean isAvailable();
}
