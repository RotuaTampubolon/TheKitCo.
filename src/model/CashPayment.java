package model;

/**
 * Concrete payment implementation: Cash.
 *
 * <p>Implements {@link PaymentMethod}. When {@link #pay(long)} is called,
 * it prints a cash-specific confirmation message. Because it implements the
 * same interface as {@link TransferPayment}, both can be used interchangeably
 * wherever a {@code PaymentMethod} reference is expected — demonstrating
 * <strong>polymorphism</strong>.</p>
 */
public class CashPayment implements PaymentMethod {

    @Override
    public void pay(long totalPrice) {
        System.out.println("Processing cash payment...");
        System.out.println("Total Price : " + Gear.formatRupiah(totalPrice));
        System.out.println("Payment Successful! Please hand over the cash to the officer.");
    }

    @Override
    public String getMethodName() {
        return "Cash";
    }
}
