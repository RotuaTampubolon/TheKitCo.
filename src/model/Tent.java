package model;

public class Tent extends Gear {

    private int capacity;

    public Tent(String name, long pricePerDay, int stock, int capacity) {
        super(name, pricePerDay, stock);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String getCategory() {
        return "Camping";
    }
}