package pertemuan10;

import java.util.Scanner;
public class mainhewan {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Nama herbivora : ");
        String namaSapi = input.nextLine();

        System.out.print("Nama karnivora : ");
        String namaSinga = input.nextLine();

        System.out.print("Nama omnivora  : ");
        String namaBeruang = input.nextLine();


        hewan sapi = new herbivora("Sapi");
        hewan singa = new karnivora("Singa");
        hewan beruang = new omnivora("Beruang");

        sapi.tampilkanInfo();
        sapi.bergerak();
        sapi.makan();

        singa.tampilkanInfo();
        singa.bergerak();
        singa.makan();

        beruang.tampilkanInfo();
        beruang.bergerak();
        beruang.makan();

        input.close();
    }
}
