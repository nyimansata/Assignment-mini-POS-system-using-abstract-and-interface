package minipos;

import java.time.LocalDateTime;

public class Transaction {
    private String transactionId;
    private double amount;
    private PaymentStatus status;
    private String paymentType;
    private LocalDateTime timestamp;

    public Transaction(String transactionId, double amount, PaymentStatus status, String paymentType) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.status = status;
        this.paymentType = paymentType;
        this.timestamp = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", amount=" + amount +
                ", status=" + status +
                ", paymentType='" + paymentType + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}