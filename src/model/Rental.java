package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Merepresentasikan satu transaksi penyewaan.
 * Sebuah Rental menghubungkan satu User dengan satu Gear
 * beserta durasi dan total harga sewa.
 */
public class Rental {

    // Counter statis untuk ID unik
    private static int idCounter = 1;

    private int       id;
    private User      user;          // Siapa yang menyewa
    private Gear      gear;          // Apa yang disewa
    private int       durationDays;  // Berapa hari
    private long      totalPrice;    // Harga total (dihitung saat buat)
    private LocalDate rentalDate;    // Tanggal transaksi

    // ─────────────────────────── Constructor ───────────────────────────

    /**
     * Membuat rental baru dan langsung menghitung total harga.
     *
     * @param user         User yang menyewa
     * @param gear         Gear yang disewa
     * @param durationDays Durasi penyewaan (hari)
     */
    public Rental(User user, Gear gear, int durationDays) {
        this.id           = idCounter++;
        this.user         = user;
        this.gear         = gear;
        this.durationDays = durationDays;
        this.totalPrice   = gear.getPricePerDay() * durationDays; // Kalkulasi harga
        this.rentalDate   = LocalDate.now();
    }

    // ─────────────────────────── Getters ───────────────────────────────

    public int       getId()           { return id; }
    public User      getUser()         { return user; }
    public Gear      getGear()         { return gear; }
    public int       getDurationDays() { return durationDays; }
    public long      getTotalPrice()   { return totalPrice; }
    public LocalDate getRentalDate()   { return rentalDate; }

    // ─────────────────────────── Display ───────────────────────────────

    @Override
    public String toString() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd MMM yyyy");
        return String.format(
                "[Rental #%d] %s  ->  %s  |  %d hari  |  Total: %s  |  Tgl: %s",
                id,
                user.getName(),
                gear.getName(),
                durationDays,
                Gear.formatRupiah(totalPrice),
                rentalDate.format(fmt)
        );
    }
}
