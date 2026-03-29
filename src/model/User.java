package model;

/**
 * Merepresentasikan pengguna (customer) dalam sistem rental.
 * Setiap user memiliki ID unik yang di-generate otomatis.
 */
public class User {

    // Counter statis untuk membuat ID unik secara otomatis
    private static int idCounter = 1;

    private int    id;
    private String name;
    private String phone;

    // ─────────────────────────── Constructor ───────────────────────────

    /**
     * Membuat user baru.
     *
     * @param name  Nama lengkap pengguna
     * @param phone Nomor telepon pengguna
     */
    public User(String name, String phone) {
        this.id    = idCounter++;   // Assign ID lalu naikkan counter
        this.name  = name;
        this.phone = phone;
    }

    // ─────────────────────────── Getters ───────────────────────────────

    public int    getId()    { return id; }
    public String getName()  { return name; }
    public String getPhone() { return phone; }

    // ─────────────────────────── Setters ───────────────────────────────

    public void setName(String name)   { this.name  = name; }
    public void setPhone(String phone) { this.phone = phone; }

    // ─────────────────────────── Display ───────────────────────────────

    @Override
    public String toString() {
        return String.format("[ID: %d] %s (Telp: %s)", id, name, phone);
    }
}
