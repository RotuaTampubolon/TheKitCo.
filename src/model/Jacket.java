package model;

public class Jacket extends Gear {

    private String size;

    public Jacket(String name, long pricePerDay, int stock, String size) {
        super(name, pricePerDay, stock);
        this.size = size;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public String getCategory() {
        return "Camping";
    }
}