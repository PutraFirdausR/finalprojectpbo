// Author: Putra Firdaus
// File: MainCLI.java

import java.util.InputMismatchException;
import java.util.Scanner;

public class MainCLI {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ManajerPesanan manajer = new ManajerPesanan();
        
        Lapangan lapangan1 = new Lapangan("A-Vinyl", 100000);
        Lapangan lapangan2 = new LapanganSintetis("B-Sintetis", 120000, "Monofilament");

        boolean jalan = true;

        System.out.println("======================================");
        System.out.println("   SISTEM BOOKING LAPANGAN FUTSAL");
        System.out.println("======================================");

        do {
            System.out.println("\nMenu Utama:");
            System.out.println("1. Booking Lapangan");
            System.out.println("2. Lihat Riwayat Booking");
            System.out.println("3. Simpan & Keluar");
            System.out.print("Pilih menu (1/2/3): ");

            int pilihanMenu = 0;
            
            try {
                pilihanMenu = input.nextInt();
                input.nextLine(); 
            } catch (InputMismatchException e) {
                System.out.println("\n[X] Error: Masukkan angka, bukan huruf!");
                input.nextLine(); 
                continue; 
            }

            switch (pilihanMenu) {
                case 1:
                    System.out.print("\nMasukkan Nama Penyewa: ");
                    String nama = input.nextLine();

                    System.out.println("\nPilih Lapangan:");
                    lapangan1.tampilDetail();
                    lapangan2.tampilDetail();
                    System.out.print("Pilih (A/B): ");
                    String pilihLap = input.nextLine();

                    Lapangan lapanganTerpilih = null;

                    if (pilihLap.equalsIgnoreCase("A")) {
                        lapanganTerpilih = lapangan1;
                    } else if (pilihLap.equalsIgnoreCase("B")) {
                        lapanganTerpilih = lapangan2;
                    } else {
                        System.out.println("[X] Pilihan lapangan tidak valid. Batal booking.");
                        break;
                    }

                    System.out.print("Lama sewa (jam): ");
                    int jam = 0;
                    try {
                        jam = input.nextInt();
                    } catch (InputMismatchException e) {
                        System.out.println("\n[X] Error: Masukkan angka untuk jam!");
                        input.nextLine();
                        break;
                    }

                    if (jam > 0) {
                        Pesanan pesananBaru = new Pesanan(nama, lapanganTerpilih, jam);
                        manajer.tambahPesanan(pesananBaru);
                    } else {
                        System.out.println("[X] Lama sewa minimal 1 jam.");
                    }
                    break;

                case 2:
                    manajer.tampilkanRiwayat();
                    break;

                case 3:
                    manajer.simpanKeFile();
                    jalan = false;
                    System.out.println("Terima kasih telah menggunakan sistem ini!");
                    break;

                default:
                    System.out.println("\n[X] Pilihan tidak ada di menu.");
            }

        } while (jalan);

        input.close();
    }
}