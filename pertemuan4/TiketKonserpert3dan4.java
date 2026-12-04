package pertemuan4;

import java.util.Scanner;

public class TiketKonserpert3dan4 {
    static Scanner input = new Scanner(System.in);

    //P2: Pilihan Tiket (variabel dan tipe data)
    static String tiket1 = "VIP";
    static int harga1 = 500000;

    static String tiket2 = "Reguler";
    static int harga2 = 300000;

    //Function Tampilan Daftar
    public static void tampilanDaftar() {
        System.out.println("== Pemesanan Tiket Konser Mahalini ==");
        System.out.println("No Jenis Tiket Harga");
        System.out.println("1. " + tiket1 + " Rp " + harga1);
        System.out.println("2. " + tiket2 + " Rp " + harga2);
    }

    //Function bukti pemesanan
    public static void buktiPemesanan(String namaPembeli, String jenis, int harga, int jumlah, int total) {
        System.out.println("== Bukti Pemesanan ==");
        System.out.println("Nama pembeli: " + namaPembeli);
        System.out.println("Jenis tiket: " + jenis);
        System.out.println("Harga tiket: " + harga);
        System.out.println("jumlah tiket: " + jumlah);
        System.out.println("Total    : " + total);
        System.out.println("== Pemesanan Selesai ==");
    }

    public static void main(String[] args) {

        String namaPembeli;
        int pilihan;
        int harga;
        int jumlah;
        int total;
        String jenis;

        tampilanDaftar();

        System.out.print("Nama pembeli: ");
        namaPembeli = input.nextLine();

        System.out.print("Pilih jenis tiket: ");
        pilihan = input.nextInt();

        System.out.print("Jumlah tiket: ");
        jumlah = input.nextInt();

        if (pilihan == 1) {
            jenis = tiket1;
            harga = harga1;
        } else {
            jenis = tiket2;
            harga = harga2;
        }

        total = harga * jumlah;

        System.out.println();

        buktiPemesanan(
            namaPembeli, jenis, harga, jumlah, total
        );

    }
}
