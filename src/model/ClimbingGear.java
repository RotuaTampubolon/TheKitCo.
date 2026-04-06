package model;

/**
 * Gear subtype for climbing category items.
 */
public class ClimbingGear extends Gear {

    private String climbingType;

    public ClimbingGear(String name, long pricePerDay, int stock, String climbingType) {
        super(name, pricePerDay, stock);
        this.climbingType = climbingType;
    }

    public String getClimbingType() {
        return climbingType;
    }

    public void setClimbingType(String climbingType) {
        this.climbingType = climbingType;
    }

    @Override
    public String getCategory() {
        return "Climbing";
    }

    @Override
    public String toString() {
        return String.format("%s | Type: %s", super.toString(), climbingType);
    }
}
