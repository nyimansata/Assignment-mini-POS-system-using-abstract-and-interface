package minipos;

public class EWalletPayment extends PaymentMethod {
    private String walletId;

    public EWalletPayment(double amount, String walletId) {
        super(amount);
        this.walletId = walletId;
    }

    @Override
    public boolean processPayment() {
        try {
            // Simulate e-wallet payment processing
            if (walletId == null || walletId.isEmpty()) {
                throw new IllegalArgumentException("Invalid wallet ID");
            }
            // Assume success if walletId is valid
            this.status = PaymentStatus.SUCCESS;
            return true;
        } catch (Exception e) {
            this.status = PaymentStatus.FAILED;
            return false;
        }
    }
}