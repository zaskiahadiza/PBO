package pertemuan4;

import java.util.Scanner;

public class TiketKonserpert1dan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Pemesanan Tiket Konser Mahalini ===");

        System.out.print("Nama pembeli          : ");
        String namaPembeli = input.nextLine();

        System.out.println("\n Pilihan Tiket:");
        System.out.println("1. VIP      - Rp500000");
        System.out.println("2. Regular  - Rp300000");

        int hargaVIP = 500000;
        int hargaRegular = 300000;

        System.out.print("Jumlah tiket VIP      : ");
        int jumlahVIP = input.nextInt();

        System.out.print("Jumlah tiket Regular  : ");
        int jumlahRegular = input.nextInt();

        int totalHarga = (hargaVIP * jumlahVIP) + (hargaRegular * jumlahRegular);

        System.out.println("\n === Detail Pemesanan ===");
        System.out.println("Nama Pembeli    : " + namaPembeli);
        System.out.println("Harga VIP       : Rp" + hargaVIP);
        System.out.println("Jumlah VIP      : " + jumlahVIP);
        System.out.println("Harga Regular   : Rp" + hargaRegular);
        System.out.println("Jumlah Regular  : " + jumlahRegular);
        System.out.println("Total Harga     : Rp" + totalHarga);

        System.out.println("=== Pemesanan Berhasil ====");

        input.close();
    }
}
