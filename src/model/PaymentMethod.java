package model;

/**
 * Interface representing a payment method in The Kit Co. rental system.
 *
 * <p>Any concrete payment strategy (Cash, Transfer, etc.) must implement
 * this interface. This enables <strong>polymorphism</strong>: the Rental class
 * can work with any payment type through a single reference of type
 * {@code PaymentMethod}, without knowing the concrete implementation.</p>
 *
 * <p>Design principle: Program to an interface, not an implementation.</p>
 */
public interface PaymentMethod {

    /**
     * Processes a payment for the given total amount.
     *
     * @param totalPrice the total amount (in Rupiah) to be paid
     */
    void pay(long totalPrice);

    /**
     * Returns a human-readable name for this payment method.
     *
     * @return payment method name (e.g. "Cash", "Transfer")
     */
    String getMethodName();
}
