import model.Gear;
import model.Rental;
import model.User;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * ╔══════════════════════════════════════════╗
 * ║     THE KIT CO. – Outdoor Gear Rental    ║
 * ║         Main Application Entry Point     ║
 * ╚══════════════════════════════════════════╝
 *
 * Minggu 1-6: Fondasi sistem menggunakan konsep dasar Java
 *  - Kelas & Objek, Encapsulation
 *  - ArrayList sebagai penyimpanan in-memory
 *  - Control flow (if/else, switch)
 *  - Basic exception handling
 */
public class Main {

    // ─────────────────── In-memory data stores ──────────────────────────
    private static ArrayList<User>   users   = new ArrayList<>();
    private static ArrayList<Gear>   gears   = new ArrayList<>();
    private static ArrayList<Rental> rentals = new ArrayList<>();

    private static Scanner scanner = new Scanner(System.in);

    // ────────────────────────────────────────────────────────────────────
    public static void main(String[] args) {
        seedGear();          // Pre-load contoh peralatan
        printWelcome();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addUser();
                    break;
                case "2":
                    viewGear();
                    break;
                case "3":
                    createRental();
                    break;
                case "4":
                    viewUsers();
                    break;
                case "5":
                    viewRentals();
                    break;
                case "---":
                    running = false;
                    printGoodbye();
                    break;
                default:
                    printError("Pilihan tidak valid. Coba lagi.");
            }
        }

        scanner.close();
    }

    // ═══════════════════════════════════════════════════════════════════
    //  MENU & NAVIGATION
    // ═══════════════════════════════════════════════════════════════════

    /** Cetak banner sambutan */
    private static void printWelcome() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║     THE KIT CO Outdoor Gear Rental    ║");
        System.out.println("║         Sistem Penyewaan Peralatan       ║");
        System.out.println("╚══════════════════════════════════════════╝");
        System.out.println();
    }

    /** Cetak menu utama */
    private static void printMenu() {
        System.out.println();
        System.out.println("=== Menu Utama ===");
        System.out.println("1. Tambah User");
        System.out.println("2. Lihat Peralatan");
        System.out.println("3. Sewa Peralatan");
        System.out.println("4. Lihat Semua User");
        System.out.println("5. Lihat Riwayat Rental");
        System.out.println("---");
        System.out.print("> Pilih: ");
    }

    private static void printGoodbye() {
        System.out.println();
        System.out.println("Terima kasih telah menggunakan The Kit Co.!");
        System.out.println("Sampai jumpa di petualangan berikutnya! 🏕️");
    }

    // ═══════════════════════════════════════════════════════════════════
    //  FEATURE: TAMBAH USER
    // ═══════════════════════════════════════════════════════════════════

    private static void addUser() {
        System.out.println("\n── Tambah User Baru ──");

        System.out.print("Masukkan Nama  : ");
        String name = scanner.nextLine().trim();

        System.out.print("Masukkan No. Telepon: ");
        String phone = scanner.nextLine().trim();

        // Validasi input tidak boleh kosong
        if (name.isEmpty() || phone.isEmpty()) {
            printError("Nama dan nomor telepon tidak boleh kosong.");
            return;
        }

        User newUser = new User(name, phone);
        users.add(newUser);

        System.out.println();
        printSuccess("User berhasil ditambahkan! " + newUser);
    }

    // ═══════════════════════════════════════════════════════════════════
    //  FEATURE: LIHAT PERALATAN
    // ═══════════════════════════════════════════════════════════════════

    private static void viewGear() {
        System.out.println("\n── Daftar Peralatan Outdoor ──");

        if (gears.isEmpty()) {
            System.out.println("Belum ada peralatan terdaftar.");
            return;
        }

        System.out.println();
        for (Gear g : gears) {
            System.out.println("  " + g);
        }
    }

    // ═══════════════════════════════════════════════════════════════════
    //  FEATURE: BUAT RENTAL
    // ═══════════════════════════════════════════════════════════════════

    private static void createRental() {
        System.out.println("\n── Sewa Peralatan ──");

        // Pastikan ada user dan gear
        if (users.isEmpty()) {
            printError("Belum ada user. Silakan tambah user terlebih dahulu (Menu 1).");
            return;
        }

        // Tampilkan daftar user untuk referensi
        System.out.println("\nDaftar User:");
        for (User u : users) {
            System.out.println("  " + u);
        }

        // Pilih User berdasarkan ID
        System.out.print("\nMasukkan ID User: ");
        int userId = readPositiveInt();
        if (userId < 0) return;

        User selectedUser = findUserById(userId);
        if (selectedUser == null) {
            printError("User dengan ID " + userId + " tidak ditemukan.");
            return;
        }

        // Tampilkan gear yang tersedia
        viewGear();

        // Pilih Gear berdasarkan ID
        System.out.print("\nMasukkan ID Gear: ");
        int gearId = readPositiveInt();
        if (gearId < 0) return;

        Gear selectedGear = findGearById(gearId);
        if (selectedGear == null) {
            printError("Gear dengan ID " + gearId + " tidak ditemukan.");
            return;
        }

        // Cek stok
        if (!selectedGear.isAvailable()) {
            printError("Maaf, " + selectedGear.getName() + " sedang habis/tidak tersedia.");
            return;
        }

        // Input durasi
        System.out.print("Masukkan Durasi Sewa (hari): ");
        int duration = readPositiveInt();
        if (duration <= 0) {
            printError("Durasi harus minimal 1 hari.");
            return;
        }

        // Buat rental, kurangi stok
        Rental rental = new Rental(selectedUser, selectedGear, duration);
        selectedGear.decrementStock();
        rentals.add(rental);

        // Tampilkan ringkasan
        System.out.println();
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│         RINGKASAN TRANSAKSI RENTAL       │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.printf("│  Penyewa  : %-29s│%n", selectedUser.getName());
        System.out.printf("│  Peralatan: %-29s│%n", selectedGear.getName());
        System.out.printf("│  Durasi   : %-25s%s│%n", duration + " hari", "    ");
        System.out.printf("│  Harga/hr : %-29s│%n", Gear.formatRupiah(selectedGear.getPricePerDay()));
        System.out.println("├─────────────────────────────────────────┤");
        System.out.printf("│  TOTAL    : %-29s│%n", Gear.formatRupiah(rental.getTotalPrice()));
        System.out.println("└─────────────────────────────────────────┘");
        System.out.println();
        printSuccess("Rental berhasil dibuat! (Rental ID: #" + rental.getId() + ")");
    }

    // ═══════════════════════════════════════════════════════════════════
    //  FEATURE: LIHAT SEMUA USER
    // ═══════════════════════════════════════════════════════════════════

    private static void viewUsers() {
        System.out.println("\n── Daftar Semua User ──");

        if (users.isEmpty()) {
            System.out.println("Belum ada user terdaftar.");
            return;
        }

        System.out.println();
        for (User u : users) {
            System.out.println("  " + u);
        }
        System.out.println("\nTotal: " + users.size() + " user");
    }

    // ═══════════════════════════════════════════════════════════════════
    //  FEATURE: RIWAYAT RENTAL
    // ═══════════════════════════════════════════════════════════════════

    private static void viewRentals() {
        System.out.println("\n── Riwayat Transaksi Rental ──");

        if (rentals.isEmpty()) {
            System.out.println("Belum ada transaksi rental.");
            return;
        }

        System.out.println();
        long grandTotal = 0;
        for (Rental r : rentals) {
            System.out.println("  " + r);
            grandTotal += r.getTotalPrice();
        }
        System.out.println();
        System.out.println("Total Transaksi  : " + rentals.size());
        System.out.println("Grand Total Omzet: " + Gear.formatRupiah(grandTotal));
    }

    // ═══════════════════════════════════════════════════════════════════
    //  UTILITY METHODS
    // ═══════════════════════════════════════════════════════════════════

    /** Cari User berdasarkan ID */
    private static User findUserById(int id) {
        for (User u : users) {
            if (u.getId() == id) return u;
        }
        return null;
    }

    /** Cari Gear berdasarkan ID */
    private static Gear findGearById(int id) {
        for (Gear g : gears) {
            if (g.getId() == id) return g;
        }
        return null;
    }

    /**
     * Baca integer positif dari input. Return -1 jika input tidak valid.
     * Menggunakan basic exception handling.
     */
    private static int readPositiveInt() {
        try {
            String input = scanner.nextLine().trim();
            int value = Integer.parseInt(input);
            return value;
        } catch (NumberFormatException e) {
            printError("Input harus berupa angka.");
            return -1;
        }
    }

    private static void printSuccess(String msg) {
        System.out.println("✔ " + msg);
    }

    private static void printError(String msg) {
        System.out.println("✘ ERROR: " + msg);
    }

    // ═══════════════════════════════════════════════════════════════════
    //  SEED DATA – Pre-load contoh peralatan
    // ═══════════════════════════════════════════════════════════════════

    /**
     * Mengisi daftar gear dengan data awal supaya aplikasi
     * langsung bisa digunakan tanpa perlu input manual.
     */
    private static void seedGear() {
        gears.add(new Gear("Tenda Dome 4P",       100_000, 5));
        gears.add(new Gear("Carrier 60L",           50_000, 10));
        gears.add(new Gear("Jaket Gunung",          35_000, 8));
        gears.add(new Gear("Sleeping Bag",          25_000, 12));
        gears.add(new Gear("Matras Gulung",         15_000, 15));
        gears.add(new Gear("Headlamp",              20_000, 20));
        gears.add(new Gear("Trekking Pole (pair)", 30_000, 6));
        gears.add(new Gear("Water Filter",          40_000, 4));
    }
}
