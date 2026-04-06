package model;

/**
 * Gear subtype for camping category items.
 */
public class CampingGear extends Gear {

    private String campingType;

    public CampingGear(String name, long pricePerDay, int stock, String campingType) {
        super(name, pricePerDay, stock);
        this.campingType = campingType;
    }

    public String getCampingType() {
        return campingType;
    }

    public void setCampingType(String campingType) {
        this.campingType = campingType;
    }

    @Override
    public String getCategory() {
        return "Camping";
    }

    @Override
    public String toString() {
        return String.format("%s | Type: %s", super.toString(), campingType);
    }
}
