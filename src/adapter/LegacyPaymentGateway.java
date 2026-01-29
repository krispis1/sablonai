package adapter;

public class LegacyPaymentGateway {
    
    private boolean systemOnline = true;
    private int transactionCounter = 1000;

    public int executeTransaction(String accountNumber, long amountInCents, int currencyCode) {
        if (!systemOnline) {
            return -1;
        }
        if (accountNumber == null || accountNumber.isEmpty()) {
            return -2;
        }
        if (amountInCents <= 0) {
            return -3;
        }
        if (currencyCode < 0) {
            return -4;
        }
        transactionCounter++;
        return transactionCounter;
    }

    public int reverseTransaction(int transactionRef, long amountInCents) {
        if (!systemOnline) {
            return -1;
        }
        if (transactionRef <= 0) {
            return -2;
        }
        if (amountInCents <= 0) {
            return -3;
        }
        transactionCounter++;
        return transactionCounter;
    }

    public String checkStatus() {
        return systemOnline ? "ONLINE" : "OFFLINE";
    }

    public void setSystemOnline(boolean online) {
        this.systemOnline = online;
    }
}
