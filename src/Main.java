import model.Admin;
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
import java.util.Scanner;

/**
 * Entry point for The Kit Co. Outdoor Gear Rental System.
 *
 * <h3>Week 11 – Generics, Record, Nested Construct</h3>
 * <ul>
 *   <li><strong>Generics</strong>: The three {@code ArrayList} fields have been
 *       replaced with {@link Repository}&lt;T&gt; instances. A single generic class
 *       handles add / getAll / findById / remove for all entity types, eliminating
 *       repeated boilerplate.</li>
 *   <li><strong>Record</strong>: Menu option 11 builds a {@link RentalSummary}
 *       record from a chosen rental and calls its {@code display()} method.
 *       The record's canonical constructor and immutability guarantee that the
 *       snapshot cannot be mutated after creation.</li>
 *   <li><strong>Nested Construct</strong>: Price arithmetic is delegated to
 *       {@link Rental.PriceCalculator}, a static nested class inside
 *       {@code Rental} — keeping calculation logic co-located with the domain
 *       object that owns it without polluting the outer class.</li>
 * </ul>
 */
public class Main {

    // ── Week 11: generic repositories replace raw ArrayLists ────────────────
    private static final Repository<User>   userRepo   = new Repository<>();
    private static final Repository<Gear>   gearRepo   = new Repository<>();
    private static final Repository<Rental> rentalRepo = new Repository<>();

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        seedGear();
        printWelcome();

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addCustomer();
                    break;
                case "2":
                    addAdmin();
                    break;
                case "3":
                    viewGear();
                    break;
                case "4":
                    addGearByAdmin();
                    break;
                case "5":
                    removeGearByAdmin();
                    break;
                case "6":
                    createRental();
                    break;
                case "7":
                    payRental();
                    break;
                case "8":
                    returnGear();
                    break;
                case "9":
                    viewUsers();
                    break;
                case "10":
                    viewRentals();
                    break;
                case "11":
                    viewRentalSummary();   // NEW – Week 11
                    break;
                case "---":
                    running = false;
                    printGoodbye();
                    break;
                default:
                    printError("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }

    // ─────────────────────────── Menu ──────────────────────────────────────

    private static void printWelcome() {
        System.out.println();
        System.out.println("=== Outdoor Gear Rental System ===");
        System.out.println("=== The Kit Co. ===");
        System.out.println();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1.  Add Customer");
        System.out.println("2.  Add Admin");
        System.out.println("3.  View Gear (Grouped by Category)");
        System.out.println("4.  Add Gear (Admin)");
        System.out.println("5.  Remove Gear (Admin)");
        System.out.println("6.  Rent Gear");
        System.out.println("7.  Pay Rental");
        System.out.println("8.  Return Gear");
        System.out.println("9.  View Users");
        System.out.println("10. View Rentals");
        System.out.println("11. View Rental Summary");  // NEW – Week 11
        System.out.println("---");
        System.out.print("> Choose: ");
    }

    private static void printGoodbye() {
        System.out.println();
        System.out.println("Thank you for using The Kit Co.!");
    }

    // ─────────────────────────── Customer / Admin ──────────────────────────

    private static void addCustomer() {
        System.out.println();
        System.out.println("-- Add Customer --");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            printError("Name and phone number cannot be empty.");
            return;
        }

        userRepo.add(new Customer(name, phone));
        printSuccess("Customer added successfully!");
    }

    private static void addAdmin() {
        System.out.println();
        System.out.println("-- Add Admin --");
        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter Phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Enter Admin Code: ");
        String adminCode = scanner.nextLine().trim();

        if (name.isEmpty() || phone.isEmpty() || adminCode.isEmpty()) {
            printError("Name, phone number, and admin code cannot be empty.");
            return;
        }

        userRepo.add(new Admin(name, phone, adminCode));
        printSuccess("Admin added successfully!");
    }

    // ─────────────────────────── Gear ──────────────────────────────────────

    private static void viewGear() {
        System.out.println();
        System.out.println("Available Gear (Grouped by Category):");

        if (gearRepo.isEmpty()) {
            System.out.println("No gear available.");
            return;
        }

        printGearByCategory("Camping");
        printGearByCategory("Climbing");
    }

    private static void printGearByCategory(String category) {
        System.out.println();
        System.out.println("Category: " + category);

        boolean found = false;
        // getAll() returns an unmodifiable List – generic repository in action
        for (Gear gear : gearRepo.getAll()) {
            if (gear.getCategory().equalsIgnoreCase(category)) {
                found = true;
                System.out.printf("%d. %s - %s/day (Stock: %d)%n",
                        gear.getId(),
                        gear.getName(),
                        Gear.formatRupiah(gear.getPricePerDay()),
                        gear.getStock());
            }
        }

        if (!found) {
            System.out.println("No gear in this category.");
        }
    }

    private static void addGearByAdmin() {
        System.out.println();
        System.out.println("-- Add Gear (Admin) --");

        Admin admin = authenticateAdmin();
        if (admin == null) {
            return;
        }

        System.out.println("Choose Category:");
        System.out.println("1. Camping");
        System.out.println("2. Climbing");
        System.out.print("> Choose: ");
        String categoryChoice = scanner.nextLine().trim();

        if (!categoryChoice.equals("1") && !categoryChoice.equals("2")) {
            printError("Invalid category choice.");
            return;
        }

        System.out.print("Enter Gear Name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            printError("Gear name cannot be empty.");
            return;
        }

        System.out.print("Enter Price Per Day: ");
        long pricePerDay = readPositiveLong();
        if (pricePerDay <= 0) {
            printError("Price must be a positive number.");
            return;
        }

        System.out.print("Enter Stock: ");
        int stock = readPositiveInt();
        if (stock <= 0) {
            printError("Stock must be a positive number.");
            return;
        }

        System.out.print("Enter Item Type (example: Tenda, Harness): ");
        String itemType = scanner.nextLine().trim();
        if (itemType.isEmpty()) {
            printError("Item type cannot be empty.");
            return;
        }

        Gear newGear;
        if (categoryChoice.equals("1")) {
            newGear = new CampingGear(name, pricePerDay, stock, itemType);
        } else {
            newGear = new ClimbingGear(name, pricePerDay, stock, itemType);
        }

        gearRepo.add(newGear);
        printSuccess("Gear added successfully by " + admin.getName() + "!");
    }

    private static void removeGearByAdmin() {
        System.out.println();
        System.out.println("-- Remove Gear (Admin) --");

        Admin admin = authenticateAdmin();
        if (admin == null) {
            return;
        }

        if (gearRepo.isEmpty()) {
            printError("No gear available to remove.");
            return;
        }

        viewGear();
        System.out.print("Enter Gear ID to remove: ");
        int gearId = readPositiveInt();
        if (gearId < 0) {
            return;
        }

        // Generic findById replaces manual loop
        Gear selectedGear = gearRepo.findById(gearId);
        if (selectedGear == null) {
            printError("Gear with ID " + gearId + " not found.");
            return;
        }

        gearRepo.remove(selectedGear);
        printSuccess("Gear removed successfully by " + admin.getName() + "!");
    }

    // ─────────────────────────── Rental ────────────────────────────────────

    private static void createRental() {
        System.out.println();
        System.out.println("-- Rent Gear --");

        Customer selectedCustomer = pickCustomer();
        if (selectedCustomer == null) return;

        if (gearRepo.isEmpty()) {
            printError("No gear available.");
            return;
        }

        viewGear();

        System.out.print("Enter Gear ID: ");
        int gearId = readPositiveInt();
        if (gearId < 0) return;

        Gear selectedGear = gearRepo.findById(gearId);
        if (selectedGear == null) {
            printError("Gear with ID " + gearId + " not found.");
            return;
        }

        if (!selectedGear.isAvailable()) {
            printError(selectedGear.getName() + " is not available.");
            return;
        }

        System.out.print("Enter Duration (hari): ");
        int duration = readPositiveInt();
        if (duration <= 0) {
            printError("Duration must be at least 1 day.");
            return;
        }

        Rental rental = new Rental(selectedCustomer, selectedGear, duration);
        selectedGear.decrementStock();
        rentalRepo.add(rental);

        System.out.println();
        System.out.println("Rental #" + rental.getId() + " created!");
        System.out.println("Total Price : " + Gear.formatRupiah(rental.getTotalPrice()));
        System.out.println("Status      : " + rental.getStatus());
        printSuccess("Rental created! Proceed to option 7 to complete payment.");
    }

    /**
     * Week 10 – Pay an existing ONGOING rental.
     *
     * <p>The user picks a rental then picks a payment method. The chosen
     * {@link PaymentMethod} object is passed into {@link Rental#processPayment(PaymentMethod)},
     * which calls {@code method.pay()} — <strong>polymorphism</strong> in action.</p>
     */
    private static void payRental() {
        System.out.println();
        System.out.println("-- Pay Rental --");

        // Filter only ONGOING rentals using the generic repository's getAll()
        ArrayList<Rental> unpaid = new ArrayList<>();
        for (Rental r : rentalRepo.getAll()) {
            if (r.getStatus() == RentalStatus.ONGOING) {
                unpaid.add(r);
            }
        }

        if (unpaid.isEmpty()) {
            printError("No pending (ONGOING) rentals to pay.");
            return;
        }

        System.out.println("Pending Rentals:");
        for (Rental r : unpaid) {
            System.out.printf("  Rental #%d | %s | %s | Total: %s%n",
                    r.getId(),
                    r.getCustomer().getName(),
                    r.getGear().getName(),
                    Gear.formatRupiah(r.getTotalPrice()));
        }

        System.out.print("Enter Rental ID to pay: ");
        int rentalId = readPositiveInt();
        if (rentalId < 0) return;

        Rental selectedRental = rentalRepo.findById(rentalId);
        if (selectedRental == null) {
            printError("Rental #" + rentalId + " not found.");
            return;
        }
        if (selectedRental.getStatus() != RentalStatus.ONGOING) {
            printError("Rental #" + rentalId + " is not in ONGOING status.");
            return;
        }

        // Choose payment method
        System.out.println();
        System.out.println("Choose Payment Method:");
        System.out.println("1. Cash");
        System.out.println("2. Transfer");
        System.out.print("> Choose: ");
        String methodChoice = scanner.nextLine().trim();

        // Polymorphism: both options referenced via the PaymentMethod interface
        PaymentMethod method;
        switch (methodChoice) {
            case "1":
                method = new CashPayment();
                break;
            case "2":
                method = new TransferPayment();
                break;
            default:
                printError("Invalid payment method choice.");
                return;
        }

        System.out.println();
        boolean paid = selectedRental.processPayment(method);
        if (paid) {
            System.out.println("Status      : " + selectedRental.getStatus());
            printSuccess("Payment completed via " + method.getMethodName() + "!");
        }
    }

    /**
     * Week 10 – Return gear for a PAID rental.
     * Restores gear stock and sets status to RETURNED.
     */
    private static void returnGear() {
        System.out.println();
        System.out.println("-- Return Gear --");

        ArrayList<Rental> paid = new ArrayList<>();
        for (Rental r : rentalRepo.getAll()) {
            if (r.getStatus() == RentalStatus.PAID) {
                paid.add(r);
            }
        }

        if (paid.isEmpty()) {
            printError("No paid rentals ready to be returned.");
            return;
        }

        System.out.println("Paid Rentals (ready to return):");
        for (Rental r : paid) {
            System.out.printf("  Rental #%d | %s | %s%n",
                    r.getId(),
                    r.getCustomer().getName(),
                    r.getGear().getName());
        }

        System.out.print("Enter Rental ID to return: ");
        int rentalId = readPositiveInt();
        if (rentalId < 0) return;

        Rental selectedRental = rentalRepo.findById(rentalId);
        if (selectedRental == null) {
            printError("Rental #" + rentalId + " not found.");
            return;
        }

        boolean returned = selectedRental.returnGear();
        if (returned) {
            System.out.println("Status      : " + selectedRental.getStatus());
            printSuccess("Gear '" + selectedRental.getGear().getName() + "' has been returned. Stock updated!");
        }
    }

    private static void viewUsers() {
        System.out.println();
        System.out.println("All Users:");

        if (userRepo.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }

        for (User user : userRepo.getAll()) {
            System.out.println(user);
        }

        System.out.println("Total: " + userRepo.size() + " users");
    }

    private static void viewRentals() {
        System.out.println();
        System.out.println("Rental History:");

        if (rentalRepo.isEmpty()) {
            System.out.println("No rental transactions yet.");
            return;
        }

        long grandTotal = 0;
        for (Rental rental : rentalRepo.getAll()) {
            System.out.println(rental);
            grandTotal += rental.getTotalPrice();
        }

        System.out.println("Total Transactions : " + rentalRepo.size());
        System.out.println("Grand Total Revenue: " + Gear.formatRupiah(grandTotal));
    }

    /**
     * Week 11 – Display a concise {@link RentalSummary} record for one rental.
     *
     * <p>This method demonstrates the Record concept: a {@code RentalSummary}
     * is built via its static factory {@link RentalSummary#from(Rental)},
     * which snapshots the rental's current state into an immutable record.
     * The record's {@link RentalSummary#display()} method handles formatting,
     * and in turn calls {@link Rental.PriceCalculator#formatRupiah(long)} from
     * the nested construct — tying all three Week 11 concepts together.</p>
     */
    private static void viewRentalSummary() {
        System.out.println();
        System.out.println("-- View Rental Summary --");

        if (rentalRepo.isEmpty()) {
            printError("No rentals available.");
            return;
        }

        System.out.println("Available Rentals:");
        for (Rental r : rentalRepo.getAll()) {
            System.out.printf("  Rental #%d | %s | %s | Status: %s%n",
                    r.getId(),
                    r.getCustomer().getName(),
                    r.getGear().getName(),
                    r.getStatus());
        }

        System.out.print("Enter Rental ID: ");
        int rentalId = readPositiveInt();
        if (rentalId < 0) return;

        // Generic findById – no manual loop needed
        Rental rental = rentalRepo.findById(rentalId);
        if (rental == null) {
            printError("Rental #" + rentalId + " not found.");
            return;
        }

        // Build the immutable Record and display it
        RentalSummary summary = RentalSummary.from(rental);
        summary.display();
    }

    // ─────────────────────────── Admin Auth ────────────────────────────────

    private static Admin authenticateAdmin() {
        ArrayList<Admin> admins = new ArrayList<>();
        for (User user : userRepo.getAll()) {
            if (user instanceof Admin) {
                admins.add((Admin) user);
            }
        }

        if (admins.isEmpty()) {
            printError("No admin available. Please add an admin first.");
            return null;
        }

        System.out.println("Admins:");
        for (Admin admin : admins) {
            System.out.printf("%d. %s%n", admin.getId(), admin.getName());
        }

        System.out.print("Enter Admin ID: ");
        int adminId = readPositiveInt();
        if (adminId < 0) return null;

        // Generic findById on userRepo, then safe downcast
        User found = userRepo.findById(adminId);
        Admin selectedAdmin = (found instanceof Admin) ? (Admin) found : null;
        if (selectedAdmin == null) {
            printError("Admin with ID " + adminId + " not found.");
            return null;
        }

        System.out.print("Enter Admin Code: ");
        String adminCode = scanner.nextLine().trim();
        if (!selectedAdmin.getAdminCode().equals(adminCode)) {
            printError("Invalid admin code.");
            return null;
        }

        return selectedAdmin;
    }

    // ─────────────────────────── Helpers ───────────────────────────────────

    private static Customer pickCustomer() {
        ArrayList<Customer> customers = new ArrayList<>();
        for (User user : userRepo.getAll()) {
            if (user instanceof Customer) {
                customers.add((Customer) user);
            }
        }

        if (customers.isEmpty()) {
            printError("No customers available. Please add a customer first.");
            return null;
        }

        System.out.println("Customers:");
        for (Customer customer : customers) {
            System.out.println(customer);
        }

        System.out.print("Enter Customer ID: ");
        int customerId = readPositiveInt();
        if (customerId < 0) return null;

        User found = userRepo.findById(customerId);
        Customer selected = (found instanceof Customer) ? (Customer) found : null;
        if (selected == null) {
            printError("Customer with ID " + customerId + " not found.");
        }
        return selected;
    }

    private static int readPositiveInt() {
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            if (value <= 0) {
                printError("Input must be a positive number.");
                return -1;
            }
            return value;
        } catch (NumberFormatException e) {
            printError("Input must be a number.");
            return -1;
        }
    }

    private static long readPositiveLong() {
        try {
            long value = Long.parseLong(scanner.nextLine().trim());
            if (value <= 0) {
                printError("Input must be a positive number.");
                return -1;
            }
            return value;
        } catch (NumberFormatException e) {
            printError("Input must be a number.");
            return -1;
        }
    }

    private static void printSuccess(String msg) {
        System.out.println("SUCCESS: " + msg);
    }

    private static void printError(String msg) {
        System.out.println("ERROR: " + msg);
    }

    // ─────────────────────────── Seed Data ─────────────────────────────────

    private static void seedGear() {
        // Camping gear
        gearRepo.add(new CampingGear("Tenda",        100_000, 5, "Tent"));
        gearRepo.add(new CampingGear("Sleeping Bag",  45_000, 8, "Sleep System"));
        gearRepo.add(new CampingGear("Matras",        25_000, 10, "Sleeping Pad"));

        // Climbing gear
        gearRepo.add(new ClimbingGear("Trekking Pole", 30_000, 7, "Pole"));
        gearRepo.add(new ClimbingGear("Carabiner",     20_000, 20, "Connector"));
        gearRepo.add(new ClimbingGear("Harness",       50_000, 6, "Safety Gear"));
    }
}
