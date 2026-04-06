package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Represents one rental transaction.
 * A Rental links one Customer with one Gear,
 * including rental duration and total price.
 */
public class Rental {

    // Counter statis untuk ID unik
    private static int idCounter = 1;

    private int       id;
    private Customer customer;
    private Gear gear;
    private int durationDays;
    private long totalPrice;
    private LocalDate rentalDate;

    // ─────────────────────────── Constructor ───────────────────────────

    /**
     * Membuat rental baru dan langsung menghitung total harga.
     *
        * @param customer     Customer who rents the gear
     * @param gear         Gear yang disewa
     * @param durationDays Durasi penyewaan (hari)
     */
    public Rental(Customer customer, Gear gear, int durationDays) {
        this.id = idCounter++;
        this.customer = customer;
        this.gear = gear;
        this.durationDays = durationDays;
        this.totalPrice = gear.getPricePerDay() * durationDays;
        this.rentalDate = LocalDate.now();
    }

    // ─────────────────────────── Getters ───────────────────────────────

    public int getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Gear getGear() {
        return gear;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public long getTotalPrice() {
        return totalPrice;
    }

    public LocalDate getRentalDate() {
        return rentalDate;
    }

    // ─────────────────────────── Display ───────────────────────────────

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd MMM yyyy");
        return String.format(
                "[Rental #%d] %s  ->  %s  |  %d hari  |  Total: %s  |  Tgl: %s",
                id,
                customer.getName(),
                gear.getName(),
                durationDays,
                Gear.formatRupiah(totalPrice),
                rentalDate.format(fmt)
        );
    }
}
