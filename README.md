# The Kit Co. 🏕️ — Outdoor Gear Rental System

> **Week 1–6 / Phase 1:** Fondasi sistem CLI menggunakan konsep dasar Java

---

## Struktur Proyek

```
TheKitCo/
├── src/
│   ├── model/
│   │   ├── User.java       # Entitas pengguna sistem
│   │   ├── Gear.java       # Entitas peralatan outdoor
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
javac -d out src/model/User.java src/model/Gear.java src/model/Rental.java src/Main.java

# 2. Jalankan
java -cp out Main
```

---

## Fitur Aplikasi

| No | Fitur | Keterangan |
|----|-------|------------|
| 1 | Tambah User | Daftarkan pelanggan baru (nama + nomor telepon) |
| 2 | Lihat Peralatan | Tampilkan semua gear beserta harga dan stok |
| 3 | Sewa Peralatan | Buat transaksi rental; harga dihitung otomatis |
| 4 | Lihat Semua User | Daftar seluruh pelanggan terdaftar |
| 5 | Lihat Riwayat Rental | Semua transaksi + grand total omzet |
| `---` | Keluar | Tutup aplikasi |

---

## Contoh Alur Interaksi

```
╔══════════════════════════════════════════╗
║     THE KIT CO. – Outdoor Gear Rental    ║
║         Sistem Penyewaan Peralatan       ║
╚══════════════════════════════════════════╝

=== Menu Utama ===
1. Tambah User
2. Lihat Peralatan
3. Sewa Peralatan
4. Lihat Semua User
5. Lihat Riwayat Rental
---
> Pilih: 1

── Tambah User Baru ──
Masukkan Nama  : Andi
Masukkan No. Telepon: 081234567890
✔ User berhasil ditambahkan! [ID: 1] Andi (Telp: 081234567890)

> Pilih: 2

── Daftar Peralatan Outdoor ──
  [ID: 1] Tenda Dome 4P          Rp100.000/hari  (Stok: 5)
  [ID: 2] Carrier 60L            Rp50.000/hari   (Stok: 10)
  [ID: 3] Jaket Gunung           Rp35.000/hari   (Stok: 8)
  ...

> Pilih: 3

── Sewa Peralatan ──
Masukkan ID User : 1
Masukkan ID Gear : 1
Masukkan Durasi  : 3

┌─────────────────────────────────────────┐
│         RINGKASAN TRANSAKSI RENTAL       │
├─────────────────────────────────────────┤
│  Penyewa  : Andi                        │
│  Peralatan: Tenda Dome 4P               │
│  Durasi   : 3 hari                      │
│  Harga/hr : Rp100.000                  │
├─────────────────────────────────────────┤
│  TOTAL    : Rp300.000                  │
└─────────────────────────────────────────┘
✔ Rental berhasil dibuat! (Rental ID: #1)
```

---

## Konsep Java yang Digunakan (Week 1–6)

| Konsep | Digunakan di |
|--------|-------------|
| **Kelas & Objek** | `User`, `Gear`, `Rental`, `Main` |
| **Encapsulation** | Semua field `private` + getter/setter |
| **ArrayList** | `users`, `gears`, `rentals` di `Main` |
| **Static counter** | Auto-generate ID di setiap model |
| **Control flow** | `switch` di menu, `if/else` di validasi |
| **Exception handling** | `try/catch NumberFormatException` di input |
| **`LocalDate`** | Tanggal transaksi di `Rental` |

---

## Peralatan Bawaan (Seed Data)

Sistem pre-load 8 jenis peralatan saat startup:

| ID | Nama | Harga/Hari | Stok |
|----|------|-----------|------|
| 1 | Tenda Dome 4P | Rp100.000 | 5 |
| 2 | Carrier 60L | Rp50.000 | 10 |
| 3 | Jaket Gunung | Rp35.000 | 8 |
| 4 | Sleeping Bag | Rp25.000 | 12 |
| 5 | Matras Gulung | Rp15.000 | 15 |
| 6 | Headlamp | Rp20.000 | 20 |
| 7 | Trekking Pole (pair) | Rp30.000 | 6 |
| 8 | Water Filter | Rp40.000 | 4 |

---

*Phase 2 akan menambahkan: inheritance, interfaces, dan file persistence.*
