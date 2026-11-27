package quiz7pert7;

import java.util.Scanner;

public class mainbarang {
    static String rupiah(int angka) {
        return "Rp" + String.format("%,d", angka).replace(',', '.');
    }
 
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
 
        barang barang = new barang("B01", "Keyboard", 150000, 10);
 
        int pilihan;
        do {
            System.out.println();
            System.out.println("=== MENU TOKO ===");
            System.out.println("1. Tampilkan Barang");
            System.out.println("2. Tambah Stok");
            System.out.println("3. Beli Barang");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu : ");
            pilihan = input.nextInt();
 
            if (pilihan == 1) {
                System.out.println();
                System.out.println("=== DATA BARANG ===");
                System.out.println("Kode Barang : " + barang.getKodeBarang());
                System.out.println("Nama Barang : " + barang.getNamaBarang());
                System.out.println("Harga       : " + rupiah(barang.getHarga()));
                System.out.println("Stok        : " + barang.getStok());
 
            } else if (pilihan == 2) {
                System.out.print("Jumlah tambah stok : ");
                int jumlah = input.nextInt();
                barang.tambahStok(jumlah);
 
            } else if (pilihan == 3) {
                System.out.print("Jumlah beli : ");
                int jumlah = input.nextInt();
 
                if (barang.jualBarang(jumlah)) {
                    System.out.println();
                    System.out.println("=== STRUK PEMBELIAN ===");
                    System.out.println("Nama Barang : " + barang.getNamaBarang());
                    System.out.println("Harga       : " + rupiah(barang.getHarga()));
                    System.out.println("Jumlah      : " + jumlah);
                    System.out.println("Subtotal    : " + rupiah(barang.hitungSubtotal(jumlah)));
                    System.out.println("Diskon 10%  : " + rupiah(barang.hitungDiskon(jumlah)));
                    System.out.println("Total Bayar : " + rupiah(barang.hitungTotal(jumlah)));
                    System.out.println("Sisa Stok   : " + barang.getStok());
                    System.out.println("Transaksi berhasil!");
                } else {
                    System.out.println("Transaksi gagal!");
                }
 
            } else if (pilihan == 4) {
                System.out.println("Terima kasih!");
 
            } else {
                System.out.println("Menu tidak valid");
            }
 
        } while (pilihan != 4);
 
        input.close();
    }
}
