package pertemuan5;

import java.util.Scanner;

public class livecode {
    static Scanner input = new Scanner(System.in);

    static String artis1 = "Mahalini";
    static String artis2 = "Lyodra";
    static String artis3 = "Rossa";

    static void pilihKonser(){
        System.out.println("\n=== Pilih Konser ===");
        System.out.println("1. " + artis1);
        System.out.println("2. " + artis2);
        System.out.println("3. " + artis3);
    }

    static String tiket1 = "VIP";
    static int harga1 = 500000;

    static String tiket2 = "Reguler";
    static int harga2 = 300000;

    static void tampilanDaftar(){
        System.out.println("\n=== Jenis Tiket Konser ===");
        System.out.println("1. " + tiket1 + " Rp " + harga1);
        System.out.println("2. " + tiket2 + " Rp " + harga2);
    }

    static void buktiPemesanan(String namaPembeli, String jenis, String konser, int harga,int jumlah,int total, int diskon, int bayar){
        System.out.println("\n=== Bukti Pemesanan ===");
        System.out.println(" Nama Pembeli: " + namaPembeli);
        System.out.println(" Pilihan konser: " + konser);
        System.out.println(" Jenis tiket: " + jenis);
        System.out.println(" jumlah tiket: " + jumlah);
        System.out.println("------------------------------");
        System.out.println(" Total harga: " + total);
        System.out.println(" jumlah diskon: " + diskon);
        System.out.println(" Total bayar: " + bayar);
        System.out.println("=== Pemesanan Selesai ===");
    }

    public static void main(String[]args){
        String namaPembeli;
        String jenis;
        String konser;
        int harga;
        int jumlah;
        int total;
        int pilihan;
        int artis;
        int diskon;
        int bayar ;
        String ulang;

        
        do {
            System.out.print("Nama Pembeli: ");
            namaPembeli = input.nextLine();

            pilihKonser();

            System.out.print("Pilih konser: ");
            artis = input.nextInt();

            // menentukan nama konser sesuai pilihan
            if(artis == 1){
                konser = artis1;
            }else if(artis == 2){
                konser = artis2;
            }else{
                konser = artis3;
            }

            tampilanDaftar();

            System.out.print("Pilih jenis tiket: ");
            pilihan = input.nextInt();

            System.out.print("Jumlah tiket: ");
            jumlah = input.nextInt();
            input.nextLine();

            if(pilihan == 1){
                jenis = tiket1;
                harga = harga1;
            }else{
                jenis = tiket2;
                harga = harga2;
            }

            total = harga * jumlah;

            if(jumlah >= 10){
                diskon = total * 5/100;
            }else {
                diskon = 0;
            }
            bayar = total - diskon;

            buktiPemesanan(namaPembeli, konser, jenis, harga, jumlah, total, diskon, bayar);

            System.out.print("Ingin pesan lagi? (y/n) : ");
            ulang = input.nextLine();
            System.out.println();

        } while(ulang.equalsIgnoreCase("y"));

        System.out.println("Terima kasih sudah memesan tiket!");
    }

}
