package model;

import model.repository.Identifiable;

import java.text.NumberFormat;
import java.util.Locale;

/**
 * Abstract base class for all outdoor gear types.
 *
 * <p>Implements {@link Identifiable} so that instances can be stored in
 * a generic {@link model.repository.Repository Repository&lt;Gear&gt;}.</p>
 */
public abstract class Gear implements Identifiable {

    private static int idCounter = 1;

    private final int id;
    private String name;
    private long pricePerDay;
    private int stock;

    protected Gear(String name, long pricePerDay, int stock) {
        this.id = idCounter++;
        this.name = name;
        this.pricePerDay = pricePerDay;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getPricePerDay() {
        return pricePerDay;
    }

    public int getStock() {
        return stock;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPricePerDay(long pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public boolean isAvailable() {
        return stock > 0;
    }

    public void decrementStock() {
        if (stock > 0) {
            stock--;
        }
    }

    public void incrementStock() {
        stock++;
    }

    /**
     * Each gear subtype must define its category.
     */
    public abstract String getCategory();

    public static String formatRupiah(long amount) {
        NumberFormat nf = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"));
        return "Rp" + nf.format(amount);
    }

    @Override
    public String toString() {
        String availability = isAvailable() ? "Stock: " + stock : "OUT OF STOCK";
        return String.format("[ID: %d] %s | Category: %s | %s/day (%s)",
                id,
                name,
                getCategory(),
                formatRupiah(pricePerDay),
                availability);
    }
}