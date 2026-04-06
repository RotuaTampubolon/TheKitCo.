# The Kit Co. 🏕️ — Outdoor Gear Rental System

> **Week 9 / Phase 2:** Refactor OOP dengan inheritance dan abstraction

---

## Struktur Proyek

```
TheKitCo/
├── src/
│   ├── model/
│   │   ├── User.java       # Abstract base untuk semua user
│   │   ├── Admin.java      # User dengan peran pengelola
│   │   ├── Customer.java   # User yang dapat melakukan rental
│   │   ├── Gear.java       # Abstract base untuk semua gear
│   │   ├── Tent.java       # Tipe gear: tenda
│   │   ├── Backpack.java   # Tipe gear: carrier / daypack
│   │   ├── Jacket.java     # Tipe gear: jaket
│   │   └── Rental.java     # Entitas transaksi penyewaan
│   └── Main.java           # Entry point & logika menu CLI
├── out/                    # Hasil kompilasi (.class files)
├── run.bat                 # Script build & run (Windows)
└── README.md
```

---

## Cara Menjalankan

### Opsi A — Menggunakan script `run.bat`

```
Double-click run.bat
```

### Opsi B — Manual (PowerShell / CMD)

```bash
# 1. Compile
javac -d out src/model/*.java src/Main.java

# 2. Jalankan
java -cp out Main
```

---

## Fitur Aplikasi

| No    | Fitur                | Keterangan                                      |
| ----- | -------------------- | ----------------------------------------------- |
| 1     | Tambah Customer      | Daftarkan pelanggan baru (nama + nomor telepon) |
| 2     | Tambah Admin         | Daftarkan admin dengan peran pengelola          |
| 3     | Lihat Peralatan      | Tampilkan semua gear beserta harga dan stok     |
| 4     | Sewa Peralatan       | Buat transaksi rental; harga dihitung otomatis  |
| 5     | Lihat Semua User     | Daftar seluruh user terdaftar                   |
| 6     | Lihat Riwayat Rental | Semua transaksi + grand total omzet             |
| `---` | Keluar               | Tutup aplikasi                                  |

---

## Contoh Alur Interaksi

```
=== Outdoor Gear Rental System ===
=== The Kit Co. ===

1. Add Customer
2. Add Admin
3. View Gear
4. Rent Gear
5. View Users
6. View Rentals
---
> Choose: 1

-- Add Customer --
Enter Name: Andi
Enter Phone: 081234567890
✔ Customer added successfully!

> Choose: 3

Available Gear:
1. Tenda Dome 4P - Rp100.000/hari (Stock: 5)
2. Carrier 60L - Rp50.000/hari (Stock: 10)
3. Jaket Gunung - Rp35.000/hari (Stock: 8)

> Choose: 4

-- Rent Gear --
Enter Customer ID: 1
Enter Gear ID: 1
Enter Duration (hari): 3

Total Price: Rp300.000
✔ Rental created successfully!
```

---

## Konsep Java yang Digunakan (Week 1–6)

| Konsep                 | Digunakan di                                                                  |
| ---------------------- | ----------------------------------------------------------------------------- |
| **Kelas & Objek**      | `User`, `Gear`, `Rental`, `Main`                                              |
| **Inheritance**        | `Admin`/`Customer` dan `Tent`/`Backpack`/`Jacket` mewarisi base class abstrak |
| **Abstraction**        | `User` dan `Gear` dibuat abstract untuk menampung perilaku bersama            |
| **Encapsulation**      | Semua field `private` + getter/setter                                         |
| **ArrayList**          | `users`, `gears`, `rentals` di `Main`                                         |
| **Static counter**     | Auto-generate ID di setiap model                                              |
| **Control flow**       | `switch` di menu, `if/else` di validasi                                       |
| **Exception handling** | `try/catch NumberFormatException` di input                                    |
| **`LocalDate`**        | Tanggal transaksi di `Rental`                                                 |

---

## Peralatan Bawaan (Seed Data)

Sistem pre-load 6 jenis peralatan saat startup:

| ID  | Nama            | Harga/Hari | Stok |
| --- | --------------- | ---------- | ---- |
| 1   | Tenda Dome 4P   | Rp100.000  | 5    |
| 2   | Carrier 60L     | Rp50.000   | 10   |
| 3   | Jaket Gunung    | Rp35.000   | 8    |
| 4   | Tenda Tunnel 2P | Rp85.000   | 3    |
| 5   | Daypack 30L     | Rp35.000   | 8    |
| 6   | Jaket Hujan     | Rp25.000   | 12   |

---

_Phase 9 menekankan inheritance dan abstraction tanpa menambah interface atau persistence._
