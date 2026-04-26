import model.CampingGear;
import model.CashPayment;
import model.ClimbingGear;
import model.Customer;
import model.Gear;
import model.PaymentMethod;
import model.Rental;
import model.RentalStatus;
import model.RentalSummary;
import model.TransferPayment;
import model.User;
import model.repository.Repository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Repository<User>   userRepo   = new Repository<>();
    private static final Repository<Gear>   gearRepo   = new Repository<>();
    private static final Repository<Rental> rentalRepo = new Repository<>();

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedGear();

        System.out.println("\n=== The Kit Co. — Outdoor Gear Rental ===\n");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": addCustomer();          break;
                case "2": viewGear();              break;
                case "3": createRental();          break;
                case "4": payRental();             break;
                case "5": viewRentals();           break;
                case "6": viewGearSortedByPrice(); break; // Week 12
                case "---":
                    running = false;
                    System.out.println("\nTerima kasih sudah menggunakan The Kit Co.!");
                    break;
                default:
                    System.out.println("ERROR: Pilihan tidak valid.");
            }
        }

        scanner.close();
    }

    // ── Menu ─────────────────────────────────────────────────────────────────

    private static void printMenu() {
        System.out.println("1. Tambah Customer");
        System.out.println("2. Lihat Gear");
        System.out.println("3. Sewa Gear");
        System.out.println("4. Bayar Rental");
        System.out.println("5. Lihat Riwayat Rental");
        System.out.println("6. Lihat Gear (Sorted by Price)"); // Week 12
        System.out.println("---");
        System.out.print("> Pilih: ");
    }

    // ── Customer ──────────────────────────────────────────────────────────────

    private static void addCustomer() {
        System.out.print("Nama: ");
        String name = scanner.nextLine().trim();
        System.out.print("Telepon: ");
        String phone = scanner.nextLine().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            System.out.println("ERROR: Nama dan telepon tidak boleh kosong.");
            return;
        }

        userRepo.add(new Customer(name, phone));
        System.out.println("SUCCESS: Customer berhasil ditambahkan!");
    }

    // ── Gear ──────────────────────────────────────────────────────────────────

    private static void viewGear() {
        System.out.println("\nDaftar Gear:");
        if (gearRepo.isEmpty()) {
            System.out.println("Tidak ada gear.");
            return;
        }
        for (Gear gear : gearRepo.getAll()) {
            System.out.println(gear);
        }
    }

    // ── Week 12: Gear Sorted by Price ────────────────────────────────────────
    //
    //  LOCAL CLASS  : GearFormatter — memformat satu baris tampilan gear.
    //                 Dijadikan local class karena hanya dipakai di metode ini.
    //
    //  ANONYMOUS CLASS (×2) : Comparator<Gear> ascending & descending.
    //                 Dibuat inline karena hanya dipakai sekali di sini.
    //
    private static void viewGearSortedByPrice() {
        if (gearRepo.isEmpty()) {
            System.out.println("Tidak ada gear.");
            return;
        }

        // ── LOCAL CLASS ────────────────────────────────────────────────────
        class GearFormatter {
            String format(int rank, Gear gear) {
                String stock = gear.isAvailable() ? "Stok: " + gear.getStock() : "HABIS";
                return String.format("%d. %-15s | %s/hari | %s",
                        rank, gear.getName(), Gear.formatRupiah(gear.getPricePerDay()), stock);
            }
        }

        System.out.println("\nUrutan:");
        System.out.println("1. Termurah dulu");
        System.out.println("2. Termahal dulu");
        System.out.print("> Pilih: ");
        String pilih = scanner.nextLine().trim();

        // ── ANONYMOUS CLASS #1 – ascending ────────────────────────────────
        Comparator<Gear> naik = new Comparator<Gear>() {
            @Override
            public int compare(Gear a, Gear b) {
                return Long.compare(a.getPricePerDay(), b.getPricePerDay());
            }
        };

        // ── ANONYMOUS CLASS #2 – descending ───────────────────────────────
        Comparator<Gear> turun = new Comparator<Gear>() {
            @Override
            public int compare(Gear a, Gear b) {
                return Long.compare(b.getPricePerDay(), a.getPricePerDay());
            }
        };

        Comparator<Gear> komparator;
        String label;

        if (pilih.equals("1")) {
            komparator = naik;
            label = "Termurah Dulu";
        } else if (pilih.equals("2")) {
            komparator = turun;
            label = "Termahal Dulu";
        } else {
            System.out.println("ERROR: Pilihan tidak valid.");
            return;
        }

        List<Gear> sorted = new ArrayList<>(gearRepo.getAll());
        Collections.sort(sorted, komparator);

        System.out.println("\nGear (" + label + "):");
        GearFormatter formatter = new GearFormatter();
        int rank = 1;
        for (Gear gear : sorted) {
            System.out.println(formatter.format(rank++, gear));
        }
    }

    // ── Rental ────────────────────────────────────────────────────────────────

    // Week 12: Local class RentalValidator dipakai di dalam createRental().
    private static void createRental() {

        // ── LOCAL CLASS ────────────────────────────────────────────────────
        // Validator hanya relevan saat membuat rental, jadi dijadikan local class.
        class RentalValidator {
            boolean gearTersedia(Gear gear) {
                return gear != null && gear.isAvailable();
            }
            boolean durasiValid(int hari) {
                return hari >= 1 && hari <= 30;
            }
        }

        // Pilih customer
        ArrayList<Customer> customers = new ArrayList<>();
        for (User u : userRepo.getAll()) {
            if (u instanceof Customer) customers.add((Customer) u);
        }
        if (customers.isEmpty()) {
            System.out.println("ERROR: Belum ada customer. Tambah dulu (menu 1).");
            return;
        }
        System.out.println("\nCustomer:");
        for (Customer c : customers) System.out.println(c);
        System.out.print("Masukkan Customer ID: ");
        int custId = readInt();
        if (custId < 0) return;

        User foundUser = userRepo.findById(custId);
        if (!(foundUser instanceof Customer)) {
            System.out.println("ERROR: Customer tidak ditemukan.");
            return;
        }
        Customer customer = (Customer) foundUser;

        // Pilih gear
        viewGear();
        System.out.print("Masukkan Gear ID: ");
        int gearId = readInt();
        if (gearId < 0) return;

        Gear gear = gearRepo.findById(gearId);
        RentalValidator validator = new RentalValidator();

        if (!validator.gearTersedia(gear)) {
            System.out.println("ERROR: Gear tidak tersedia.");
            return;
        }

        System.out.print("Durasi (hari, 1-30): ");
        int hari = readInt();
        if (hari < 0) return;

        if (!validator.durasiValid(hari)) {
            System.out.println("ERROR: Durasi harus antara 1–30 hari.");
            return;
        }

        Rental rental = new Rental(customer, gear, hari);
        gear.decrementStock();
        rentalRepo.add(rental);

        System.out.println("\nRental #" + rental.getId() + " dibuat!");
        System.out.println("Total: " + Gear.formatRupiah(rental.getTotalPrice()));
        System.out.println("Status: " + rental.getStatus());
    }

    private static void payRental() {
        ArrayList<Rental> unpaid = new ArrayList<>();
        for (Rental r : rentalRepo.getAll()) {
            if (r.getStatus() == RentalStatus.ONGOING) unpaid.add(r);
        }
        if (unpaid.isEmpty()) {
            System.out.println("Tidak ada rental yang belum dibayar.");
            return;
        }

        System.out.println("\nRental belum dibayar:");
        for (Rental r : unpaid) {
            System.out.printf("  #%d | %s | %s | %s%n",
                    r.getId(), r.getCustomer().getName(),
                    r.getGear().getName(), Gear.formatRupiah(r.getTotalPrice()));
        }

        System.out.print("Masukkan Rental ID: ");
        int id = readInt();
        if (id < 0) return;

        Rental rental = rentalRepo.findById(id);
        if (rental == null || rental.getStatus() != RentalStatus.ONGOING) {
            System.out.println("ERROR: Rental tidak ditemukan atau sudah dibayar.");
            return;
        }

        System.out.println("1. Cash\n2. Transfer");
        System.out.print("> Pilih metode: ");
        String m = scanner.nextLine().trim();

        PaymentMethod method;
        if (m.equals("1"))      method = new CashPayment();
        else if (m.equals("2")) method = new TransferPayment();
        else { System.out.println("ERROR: Pilihan tidak valid."); return; }

        rental.processPayment(method);
        System.out.println("Status: " + rental.getStatus());
    }

    private static void viewRentals() {
        if (rentalRepo.isEmpty()) {
            System.out.println("Belum ada rental.");
            return;
        }
        long total = 0;
        for (Rental r : rentalRepo.getAll()) {
            // Week 11 – Record: tampilkan lewat RentalSummary
            RentalSummary.from(r).display();
            total += r.getTotalPrice();
        }
        System.out.println("Grand Total: " + Gear.formatRupiah(total));
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private static int readInt() {
        try {
            int v = Integer.parseInt(scanner.nextLine().trim());
            if (v <= 0) { System.out.println("ERROR: Harus angka positif."); return -1; }
            return v;
        } catch (NumberFormatException e) {
            System.out.println("ERROR: Input harus berupa angka.");
            return -1;
        }
    }

    // ── Seed Data ─────────────────────────────────────────────────────────────

    private static void seedGear() {
        gearRepo.add(new CampingGear("Tenda Dome",   100_000, 5, "Tent"));
        gearRepo.add(new CampingGear("Sleeping Bag",  45_000, 8, "Sleep System"));
        gearRepo.add(new CampingGear("Matras",         25_000, 10, "Sleeping Pad"));
        gearRepo.add(new ClimbingGear("Trekking Pole", 30_000, 7, "Pole"));
        gearRepo.add(new ClimbingGear("Carabiner",     20_000, 20, "Connector"));
        gearRepo.add(new ClimbingGear("Harness",       50_000, 6, "Safety Gear"));
    }
}
