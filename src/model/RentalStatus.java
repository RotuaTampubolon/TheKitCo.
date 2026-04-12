package model;

/**
 * Enum representing the lifecycle status of a rental transaction.
 *
 * <p>Using an enum here instead of a plain String or int constant prevents
 * invalid states from ever being assigned — only these three values are legal.</p>
 *
 * <ul>
 *   <li>{@link #ONGOING}  – Rental has been created but payment not yet made.</li>
 *   <li>{@link #PAID}     – Payment has been successfully processed.</li>
 *   <li>{@link #RETURNED} – The gear has been physically returned by the customer.</li>
 * </ul>
 */
public enum RentalStatus {

    /** Rental created; awaiting payment. */
    ONGOING,

    /** Payment completed successfully. */
    PAID,

    /** Gear returned to inventory. */
    RETURNED
}
