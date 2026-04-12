package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents one rental transaction.
 *
 * <h3>Week 10 additions</h3>
 * <ul>
 *   <li>{@link RentalStatus} enum field – tracks ONGOING → PAID → RETURNED lifecycle.</li>
 *   <li>{@link PaymentMethod} field – holds whichever payment strategy was chosen.
 *       The field type is the <em>interface</em>, not a concrete class, so this
 *       class is oblivious to whether the customer paid by cash or transfer.</li>
 *   <li>{@link #processPayment(PaymentMethod)} – delegates to the chosen
 *       {@code PaymentMethod.pay()} and then updates the status, demonstrating
 *       <strong>polymorphism</strong>.</li>
 *   <li>{@link #returnGear()} – increments gear stock and marks status RETURNED.</li>
 * </ul>
 */
public class Rental {

    // Static counter for auto-incrementing IDs
    private static int idCounter = 1;

    private int          id;
    private Customer     customer;
    private Gear         gear;
    private int          durationDays;
    private long         totalPrice;
    private LocalDate    rentalDate;

    // ── Week 10 new fields ──────────────────────────────────────────────────
    /** Current lifecycle state of this rental. Starts as ONGOING. */
    private RentalStatus  status;

    /**
     * The payment method used to settle this rental.
     * Null until {@link #processPayment(PaymentMethod)} is called.
     */
    private PaymentMethod paymentMethod;

    // ─────────────────────────── Constructor ───────────────────────────────

    /**
     * Creates a new rental. Status is automatically set to {@link RentalStatus#ONGOING}.
     *
     * @param customer     Customer who rents the gear
     * @param gear         Gear being rented
     * @param durationDays Rental duration in days
     */
    public Rental(Customer customer, Gear gear, int durationDays) {
        this.id           = idCounter++;
        this.customer     = customer;
        this.gear         = gear;
        this.durationDays = durationDays;
        this.totalPrice   = gear.getPricePerDay() * durationDays;
        this.rentalDate   = LocalDate.now();
        this.status       = RentalStatus.ONGOING;   // default state
        this.paymentMethod = null;
    }

    // ─────────────────────────── Getters ───────────────────────────────────

    public int getId() { return id; }

    public Customer getCustomer() { return customer; }

    public Gear getGear() { return gear; }

    public int getDurationDays() { return durationDays; }

    public long getTotalPrice() { return totalPrice; }

    public LocalDate getRentalDate() { return rentalDate; }

    public RentalStatus getStatus() { return status; }

    public PaymentMethod getPaymentMethod() { return paymentMethod; }

    // ─────────────────────────── Business Logic ─────────────────────────────

    /**
     * Processes payment for this rental using the supplied {@link PaymentMethod}.
     *
     * <p>This is the key polymorphism point: {@code method.pay(totalPrice)} calls
     * whichever concrete implementation was passed in (Cash or Transfer).
     * The Rental class never needs to know which one.</p>
     *
     * @param method The chosen payment method (e.g. CashPayment, TransferPayment)
     * @return {@code true} if payment succeeded; {@code false} if already paid.
     */
    public boolean processPayment(PaymentMethod method) {
        if (status == RentalStatus.PAID || status == RentalStatus.RETURNED) {
            System.out.println("ERROR: This rental has already been settled.");
            return false;
        }
        this.paymentMethod = method;
        method.pay(totalPrice);              // <-- polymorphic dispatch
        this.status = RentalStatus.PAID;    // transition: ONGOING → PAID
        return true;
    }

    /**
     * Marks the gear as returned: increments stock and transitions the status
     * to {@link RentalStatus#RETURNED}.
     *
     * @return {@code true} if returned successfully; {@code false} if not yet paid.
     */
    public boolean returnGear() {
        if (status == RentalStatus.ONGOING) {
            System.out.println("ERROR: Rental must be PAID before returning the gear.");
            return false;
        }
        if (status == RentalStatus.RETURNED) {
            System.out.println("ERROR: Gear has already been returned.");
            return false;
        }
        gear.incrementStock();
        this.status = RentalStatus.RETURNED; // transition: PAID → RETURNED
        return true;
    }

    // ─────────────────────────── Display ───────────────────────────────────

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd MMM yyyy");
        String paymentInfo = (paymentMethod != null)
                ? paymentMethod.getMethodName()
                : "Not paid";
        return String.format(
                "[Rental #%d] %s  ->  %s  |  %d hari  |  Total: %s  |  Tgl: %s  |  Status: %s  |  Payment: %s",
                id,
                customer.getName(),
                gear.getName(),
                durationDays,
                Gear.formatRupiah(totalPrice),
                rentalDate.format(fmt),
                status,
                paymentInfo
        );
    }
}
