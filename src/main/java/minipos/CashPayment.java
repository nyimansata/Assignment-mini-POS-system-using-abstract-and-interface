package minipos;

public class CashPayment extends PaymentMethod {

    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    public boolean processPayment() {
        // Simulate cash payment processing
        try {
            // Assume cash payment always succeeds for simplicity
            this.status = PaymentStatus.SUCCESS;
            return true;
        } catch (Exception e) {
            this.status = PaymentStatus.FAILED;
            return false;
        }
    }
}