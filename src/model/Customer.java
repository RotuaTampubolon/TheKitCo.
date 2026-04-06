package model;

public class Customer extends User {

    public Customer(String name, String phone) {
        super(name, phone);
    }

    @Override
    public String getRole() {
        return "Customer";
    }
}