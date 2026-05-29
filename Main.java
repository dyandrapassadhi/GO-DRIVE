/*
Dyandra Naresuan Vaisaka Passadhi
255150707111030
Teknologi Informasi - B
*/

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static GoDriveRentalSystem system = new GoDriveRentalSystem();

    public static void main(String[] args) {

        boolean running = true;
        while (running) {
            tampilMenu();
            System.out.print("Pilih menu: ");
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    menuTambahKendaraan();
                    break;
                case "2":
                    system.tampilkanDaftarKendaraan();
                    break;
                case "3":
                    menuSewaKendaraan();
                    break;
                case "4":
                    menuKembalikanKendaraan();
                    break;
                case "5":
                    System.out.println("Terima kasih telah menggunakan GoDrive. Sampai jumpa!");
                    running = false;
                    break;
                default:
                    System.out.println("[ERROR] Pilihan tidak valid. Masukkan angka 1-5.");
            }
        }
        scanner.close();
    }

    static void tampilMenu() {
        System.out.println("\n====== MENU GO DRIVE RENTAL SYSTEM ======");
        System.out.println("1. Tambah Kendaraan");
        System.out.println("2. Tampilkan Daftar Armada");
        System.out.println("3. Sewa Kendaraan");
        System.out.println("4. Kembalikan Kendaraan");
        System.out.println("5. Keluar");
    }

    static void menuTambahKendaraan() {
        System.out.print("Masukkan jenis kendaraan (mobil/motor): ");
        String jenis = scanner.nextLine().trim().toLowerCase();

        System.out.print("Masukkan kode kendaraan: ");
        String kode = scanner.nextLine().trim().toUpperCase();

        System.out.print("Masukkan nama kendaraan: ");
        String nama = scanner.nextLine().trim();

        double harga = 0;
        while (true) {
            try {
                System.out.print("Masukkan harga sewa per hari: ");
                harga = Double.parseDouble(scanner.nextLine().trim());
                if (harga <= 0) throw new NumberFormatException();
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Harga harus berupa angka positif.");
            }
        }

        if (jenis.equals("mobil")) {
            int kursi = 0;
            while (true) {
                try {
                    System.out.print("Masukkan kapasitas kursi: ");
                    kursi = Integer.parseInt(scanner.nextLine().trim());
                    if (kursi <= 0) throw new NumberFormatException();
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("[ERROR] Jumlah kursi harus berupa angka positif.");
                }
            }
            system.tambahKendaraan(new Mobil(kode, nama, harga, kursi));
            System.out.println("[INFO] Kendaraan berhasil ditambahkan: " + nama + " (" + kode + ")");

        } else if (jenis.equals("motor")) {
            System.out.print("Masukkan jenis transmisi (Matik/Manual): ");
            String transmisi = scanner.nextLine().trim();
            system.tambahKendaraan(new Motor(kode, nama, harga, transmisi));
            System.out.println("[INFO] Kendaraan berhasil ditambahkan: " + nama + " (" + kode + ")");

        } else {
            System.out.println("[ERROR] Jenis kendaraan tidak valid. Gunakan 'mobil' atau 'motor'.");
        }
    }

    static void menuSewaKendaraan() {
        System.out.print("Masukkan kode kendaraan yang ingin disewa: ");
        String kode = scanner.nextLine().trim().toUpperCase();

        int lamaSewa = 0;
        while (true) {
            try {
                System.out.print("Masukkan durasi sewa (dalam hari): ");
                lamaSewa = Integer.parseInt(scanner.nextLine().trim());
                if (lamaSewa <= 0) throw new NumberFormatException();
                break;
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Durasi sewa harus berupa angka positif.");
            }
        }

        System.out.print("Apakah Anda Member VIP? (y/n): ");
        String vipInput = scanner.nextLine().trim().toLowerCase();
        boolean isVIP = vipInput.equals("y");

        try {
            system.sewaKendaraan(kode, lamaSewa, isVIP);
        } catch (KendaraanTidakTersediaException e) {
            throw new RuntimeException(e);
        }
    }

    static void menuKembalikanKendaraan() {
        System.out.print("Masukkan kode kendaraan yang ingin dikembalikan: ");
        String kode = scanner.nextLine().trim().toUpperCase();
        system.kembalikanKendaraan(kode);
    }
}