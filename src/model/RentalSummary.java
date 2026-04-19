package model;

/**
 * Immutable data carrier that summarises one completed or in-progress rental
 * for CLI display purposes.
 *
 * <h3>Week 11 – Record</h3>
 * <p>A Java {@code record} automatically generates a canonical constructor,
 * public accessors for every component, and correct {@code equals},
 * {@code hashCode}, and {@code toString} implementations, making it ideal
 * for simple, immutable view objects. No boilerplate getters or setters
 * are required.</p>
 *
 * <p>Design decision: this record is a <em>view/DTO</em>, not a domain entity.
 * It is populated from a {@link Rental} object via the static factory method
 * {@link #from(Rental)}, which keeps display concerns out of the
 * {@code Rental} class and avoids coupling the domain model to formatting.</p>
 *
 * <p>Example instantiation:</p>
 * <pre>
 *   RentalSummary summary = RentalSummary.from(rental);
 *   summary.display();
 * </pre>
 *
 * @param rentalId      unique ID of the rental transaction
 * @param customerName  full name of the renting customer
 * @param gearName      name of the rented gear
 * @param durationDays  rental duration in days
 * @param totalPrice    total rental cost in Rupiah
 * @param paymentMethod display name of the payment method used, or "Not paid"
 * @param status        current {@link RentalStatus} of the rental
 */
public record RentalSummary(
        int          rentalId,
        String       customerName,
        String       gearName,
        int          durationDays,
        long         totalPrice,
        String       paymentMethod,
        RentalStatus status
) {

    // ─────────────────────────── Static Factory ─────────────────────────────

    /**
     * Builds a {@code RentalSummary} from an existing {@link Rental}.
     *
     * <p>This factory method serves as the bridge between the mutable domain
     * object ({@code Rental}) and this immutable view record.</p>
     *
     * @param rental the source rental; must not be null
     * @return a new {@code RentalSummary} snapshot of the rental's current state
     */
    public static RentalSummary from(Rental rental) {
        String method = (rental.getPaymentMethod() != null)
                ? rental.getPaymentMethod().getMethodName()
                : "Not paid";
        return new RentalSummary(
                rental.getId(),
                rental.getCustomer().getName(),
                rental.getGear().getName(),
                rental.getDurationDays(),
                rental.getTotalPrice(),
                method,
                rental.getStatus()
        );
    }

    // ─────────────────────────── Display ────────────────────────────────────

    /**
     * Prints a formatted rental summary block to standard output.
     *
     * <p>Uses {@link Rental.PriceCalculator#formatRupiah(long)} for consistent
     * currency formatting — demonstrating cross-class collaboration with the
     * Week 11 nested construct.</p>
     */
    public void display() {
        System.out.println();
        System.out.println("Rental Summary:");
        System.out.println("  Rental ID : #" + rentalId);
        System.out.println("  Customer  : " + customerName);
        System.out.println("  Gear      : " + gearName);
        System.out.println("  Duration  : " + durationDays + " hari");
        // Reuse the nested PriceCalculator's formatRupiah to keep formatting consistent
        System.out.println("  Total     : " + Rental.PriceCalculator.formatRupiah(totalPrice));
        System.out.println("  Payment   : " + paymentMethod);
        System.out.println("  Status    : " + status);
    }
}
