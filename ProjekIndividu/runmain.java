package ProjekIndividu;

import java.util.Scanner;
 
public class runmain {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        konser artis1 = new konser("Mahalini");
        konser artis2 = new konser("Lyodra");
        konser artis3 = new konser("Rossa");

        // POLYMORPHISM: semua objek disimpan sebagai tipe tiket,
        // padahal isinya tiketVIP dan tiketReguler
        tiket tiket1 = new tiketVIP();
        tiket tiket2 = new tiketReguler();

        // Array bertipe tiket yang berisi berbagai jenis tiket
        tiket[] daftarTiket = {tiket1, tiket2};

        String ulang;

        do {
            pemesanan pesan = new pemesanan();

            System.out.print("Nama Pembeli: ");
            pesan.setNamaPembeli(input.nextLine());   

            System.out.println("\n=== Pilih Konser ===");
            System.out.println("1. " + artis1.getArtis());
            System.out.println("2. " + artis2.getArtis());
            System.out.println("3. " + artis3.getArtis());

            System.out.print("Pilih konser: ");
            int pilihKonser = input.nextInt();

            if (pilihKonser == 1) {
                pesan.setKonser(artis1);
            } else if (pilihKonser == 2) {
                pesan.setKonser(artis2);
            } else {
                pesan.setKonser(artis3);
            }

            System.out.println("\n=== Jenis Tiket Konser ===");
            // Perulangan memanggil method yang sama (tampilkanFasilitas),
            // tapi hasilnya berbeda untuk tiap jenis tiket
            for (int i = 0; i < daftarTiket.length; i++) {
                System.out.println((i + 1) + ". " + daftarTiket[i].getJenis() + " Rp " + daftarTiket[i].getHarga());
                System.out.print("   ");
                daftarTiket[i].tampilkanFasilitas();
            }

            System.out.print("Pilih jenis tiket: ");
            int pilihTiket = input.nextInt();

             if (pilihTiket == 1) {
                pesan.setTiket(tiket1);
            } else {
                pesan.setTiket(tiket2);
            }

            System.out.print("Jumlah tiket: ");
            pesan.setJumlah(input.nextInt());
            input.nextLine();

            pesan.buktiPemesanan();

            System.out.print("Ingin pesan lagi? (y/n) : ");
            ulang = input.nextLine();
            System.out.println();

        } while (ulang.equalsIgnoreCase("y"));

        System.out.println("Terima kasih sudah memesan tiket!");

        input.close();
    }
}
