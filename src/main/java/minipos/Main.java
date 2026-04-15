package minipos;

public class Main {
    public static void main(String[] args) {
        POS pos = new POS();

        // Demonstrate polymorphism with different payment methods
        PaymentMethod cashPayment = new CashPayment(100.0);
        PaymentMethod eWalletPayment = new EWalletPayment(50.0, "wallet123");
        PaymentMethod bankTransferPayment = new BankTransferPayment(200.0, "1234567890");

        // Process payments
        pos.processPayment(cashPayment);
        pos.processPayment(eWalletPayment);
        pos.processPayment(bankTransferPayment);

        // Demonstrate failed payment
        PaymentMethod invalidEWallet = new EWalletPayment(75.0, "");
        pos.processPayment(invalidEWallet);

        // Print history
        pos.printTransactionHistory();
    }
}