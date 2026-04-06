package model;

public class Backpack extends Gear {

    private int volumeLiters;

    public Backpack(String name, long pricePerDay, int stock, int volumeLiters) {
        super(name, pricePerDay, stock);
        this.volumeLiters = volumeLiters;
    }

    public int getVolumeLiters() {
        return volumeLiters;
    }

    public void setVolumeLiters(int volumeLiters) {
        this.volumeLiters = volumeLiters;
    }

    @Override
    public String getCategory() {
        return "Camping";
    }
}