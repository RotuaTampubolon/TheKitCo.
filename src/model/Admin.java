package model;

public class Admin extends User {

    private String adminCode;

    public Admin(String name, String phone, String adminCode) {
        super(name, phone);
        this.adminCode = adminCode;
    }

    @Override
    public String getRole() {
        return "Admin";
    }

    public String getAdminCode() {
        return adminCode;
    }

    public void setAdminCode(String adminCode) {
        this.adminCode = adminCode;
    }

    @Override
    public String toString() {
        return String.format("[%s #%d] %s (Phone: %s, Code: %s)",
                getRole(),
                getId(),
                getName(),
                getPhone(),
                adminCode);
    }
}