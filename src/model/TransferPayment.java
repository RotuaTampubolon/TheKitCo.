package model;

/**
 * Concrete payment implementation: Bank Transfer.
 *
 * <p>Implements {@link PaymentMethod}. When {@link #pay(long)} is called,
 * it prints a transfer-specific confirmation message including a virtual
 * account number, simulating a realistic bank transfer flow.</p>
 *
 * <p>Because it shares the same {@link PaymentMethod} interface as
 * {@link CashPayment}, the calling code (Main / Rental) does not need to
 * change when a new payment method is added — open/closed principle in action.</p>
 */
public class TransferPayment implements PaymentMethod {

    /** Simulated Bank Virtual Account number shown to the customer. */
    private static final String VIRTUAL_ACCOUNT = "8800-1234-5678-9000";

    @Override
    public void pay(long totalPrice) {
        System.out.println("Processing bank transfer...");
        System.out.println("Virtual Account : " + VIRTUAL_ACCOUNT);
        System.out.println("Total Price     : " + Gear.formatRupiah(totalPrice));
        System.out.println("Payment Successful! Transfer confirmation will be sent via WhatsApp.");
    }

    @Override
    public String getMethodName() {
        return "Transfer";
    }
}
