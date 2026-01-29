package adapter;

import java.util.Map;

public class PaymentAdapter implements PaymentProcessor {

    private final LegacyPaymentGateway legacyGateway;

    private static final Map<String, Integer> CURRENCY_CODES = Map.of(
        "USD", 840,
        "EUR", 978,
        "GBP", 826,
        "JPY", 392,
        "CAD", 124,
        "AUD", 36,
        "CHF", 756
    );

    public PaymentAdapter(LegacyPaymentGateway legacyGateway) {
        this.legacyGateway = legacyGateway;
    }

    @Override
    public PaymentResult processPayment(String customerId, double amount, String currency) {
        long amountInCents = convertToCents(amount);
        int currencyCode = convertCurrencyToCode(currency);
        
        if (currencyCode == -1) {
            return new PaymentResult(false, null, "Unsupported currency: " + currency);
        }

        int result = legacyGateway.executeTransaction(customerId, amountInCents, currencyCode);
        return translateResult(result, "Payment");
    }

    @Override
    public PaymentResult refund(String transactionId, double amount) {
        int transactionRef;
        try {
            transactionRef = Integer.parseInt(transactionId);
        } catch (NumberFormatException e) {
            return new PaymentResult(false, null, "Invalid transaction ID format");
        }

        long amountInCents = convertToCents(amount);
        int result = legacyGateway.reverseTransaction(transactionRef, amountInCents);
        return translateResult(result, "Refund");
    }

    @Override
    public boolean isAvailable() {
        return "ONLINE".equals(legacyGateway.checkStatus());
    }

    private long convertToCents(double dollars) {
        return Math.round(dollars * 100);
    }

    private int convertCurrencyToCode(String currency) {
        return CURRENCY_CODES.getOrDefault(currency.toUpperCase(), -1);
    }

    private PaymentResult translateResult(int statusCode, String operationType) {
        if (statusCode > 0) {
            return new PaymentResult(true, String.valueOf(statusCode), 
                operationType + " processed successfully");
        }
        
        String errorMessage = switch (statusCode) {
            case -1 -> "System unavailable";
            case -2 -> "Invalid account or transaction reference";
            case -3 -> "Invalid amount";
            case -4 -> "Invalid currency";
            default -> "Unknown error";
        };
        
        return new PaymentResult(false, null, operationType + " failed: " + errorMessage);
    }
}
