package pertemuan10;

import java.util.Scanner;
public class mainhewan {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // HERBIVORA
        System.out.println("=== INPUT DATA HERBIVORA ===");
        System.out.print("Masukkan nama herbivora = ");
        String namaHerbivora = input.nextLine();

        herbivora h1 = new herbivora(namaHerbivora);
        System.out.println("=== DATA HERBIVORA ===");
        h1.tampilkanInfo();
        h1.bergerak();
        h1.makan();

        // KARNIVORA
        System.out.println("\n=== INPUT DATA KARNIVORA ===");
        System.out.print("Masukkan nama karnivora = ");
        String namaKarnivora = input.nextLine();

        karnivora k1 = new karnivora(namaKarnivora);
        System.out.println("=== DATA KARNIVORA ===");
        k1.tampilkanInfo();
        k1.bergerak();
        k1.makan();

        // OMNIVORA
        System.out.println("\n=== INPUT DATA OMNIVORA ===");
        System.out.print("Masukkan nama omnivora = ");
        String namaOmnivora = input.nextLine();

        omnivora o1 = new omnivora(namaOmnivora);
        System.out.println("=== DATA OMNIVORA ===");
        o1.tampilkanInfo();
        o1.bergerak();
        o1.makan();

        input.close();
    }
}
