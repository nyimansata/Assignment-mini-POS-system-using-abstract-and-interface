package minipos;

public abstract class PaymentMethod {
    protected String transactionId;
    protected double amount;
    protected PaymentStatus status;

    public PaymentMethod(double amount) {
        this.amount = amount;
        this.transactionId = generateTransactionId();
        this.status = PaymentStatus.PENDING;
    }

    public abstract boolean processPayment();

    public String getTransactionId() {
        return transactionId;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public double getAmount() {
        return amount;
    }

    private String generateTransactionId() {
        return "TXN" + System.currentTimeMillis();
    }
}