package minipos;

public class BankTransferPayment extends PaymentMethod {
    private String accountNumber;

    public BankTransferPayment(double amount, String accountNumber) {
        super(amount);
        this.accountNumber = accountNumber;
    }

    @Override
    public boolean processPayment() {
        try {
            // Simulate bank transfer processing
            if (accountNumber == null || accountNumber.length() < 10) {
                throw new IllegalArgumentException("Invalid account number");
            }
            // Assume success if account number is valid
            this.status = PaymentStatus.SUCCESS;
            return true;
        } catch (Exception e) {
            this.status = PaymentStatus.FAILED;
            return false;
        }
    }
}