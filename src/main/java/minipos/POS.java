package minipos;

import java.util.ArrayList;
import java.util.List;

public class POS {
    private List<Transaction> transactionHistory;
    private List<Notification> notifications;

    public POS() {
        this.transactionHistory = new ArrayList<>();
        this.notifications = new ArrayList<>();
        // Add default notifications
        this.notifications.add(new EmailNotification());
        this.notifications.add(new SMSNotification());
        this.notifications.add(new PushNotification());
    }

    public void addNotification(Notification notification) {
        this.notifications.add(notification);
    }

    public boolean processPayment(PaymentMethod payment) {
        try {
            boolean success = payment.processPayment();
            Transaction transaction = new Transaction(
                payment.getTransactionId(),
                payment.getAmount(),
                payment.getStatus(),
                payment.getClass().getSimpleName()
            );
            transactionHistory.add(transaction);

            String message = "Payment of $" + payment.getAmount() + " processed. Status: " + payment.getStatus() +
                             ". Transaction ID: " + payment.getTransactionId();

            // Send notifications
            for (Notification notification : notifications) {
                notification.sendNotification(message);
            }

            return success;
        } catch (Exception e) {
            System.err.println("Error processing payment: " + e.getMessage());
            return false;
        }
    }

    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }

    public void printTransactionHistory() {
        System.out.println("Transaction History:");
        for (Transaction t : transactionHistory) {
            System.out.println(t);
        }
    }
}