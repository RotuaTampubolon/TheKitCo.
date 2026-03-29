package model;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Merepresentasikan satu jenis peralatan outdoor yang tersedia untuk disewa.
 * Contoh: Tenda, Carrier, Jaket Gunung, dsb.
 */
public class Gear {

    // Counter statis untuk ID unik
    private static int idCounter = 1;

    private int    id;
    private String name;
    private long   pricePerDay;   // Harga sewa per hari (Rupiah)
    private int    stock;         // Jumlah unit yang tersedia

    // ─────────────────────────── Constructor ───────────────────────────

    /**
     * Membuat gear baru.
     *
     * @param name       Nama peralatan
     * @param pricePerDay Harga sewa per hari dalam Rupiah
     * @param stock      Jumlah unit yang tersedia
     */
    public Gear(String name, long pricePerDay, int stock) {
        this.id           = idCounter++;
        this.name         = name;
        this.pricePerDay  = pricePerDay;
        this.stock        = stock;
    }

    // ─────────────────────────── Getters ───────────────────────────────

    public int    getId()           { return id; }
    public String getName()         { return name; }
    public long   getPricePerDay()  { return pricePerDay; }
    public int    getStock()        { return stock; }

    // ─────────────────────────── Setters ───────────────────────────────

    public void setName(String name)              { this.name         = name; }
    public void setPricePerDay(long pricePerDay)  { this.pricePerDay  = pricePerDay; }
    public void setStock(int stock)               { this.stock        = stock; }

    // ─────────────────────────── Helpers ───────────────────────────────

    /** Cek apakah stok masih tersedia */
    public boolean isAvailable() {
        return stock > 0;
    }

    /** Kurangi stok saat gear disewa */
    public void decrementStock() {
        if (stock > 0) stock--;
    }

    /** Tambah stok saat gear dikembalikan */
    public void incrementStock() {
        stock++;
    }

    // ─────────────────────────── Display ───────────────────────────────

    /** Format harga ke format Rupiah: Rp100.000 */
    public static String formatRupiah(long amount) {
        NumberFormat nf = NumberFormat.getNumberInstance(new Locale("id", "ID"));
        return "Rp" + nf.format(amount);
    }

    @Override
    public String toString() {
        String availability = isAvailable()
                ? "Stok: " + stock
                : "HABIS";
        return String.format("[ID: %d] %-20s %s/hari  (%s)",
                id, name, formatRupiah(pricePerDay), availability);
    }
}
