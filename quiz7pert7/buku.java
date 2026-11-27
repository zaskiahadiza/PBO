package quiz7pert7;

import java.util.Scanner;

public class buku {
    String judul;
    String penulis;
    int tahunTerbit;
 
    public buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }
 
    public void tampilkanInfo() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun terbit : " + tahunTerbit);
    }

    public static void main(String[]args){
        Scanner input = new Scanner (System.in);

        System.out.println("=== Buku 1 ===");
        System.out.print("Judul         : " );
        String judul1 = input.nextLine();
        System.out.print("Penulis       : " );
        String penulis1 = input.nextLine();
        System.out.print("Tahun terbit  : " );
        int tahun1 = input.nextInt();

        input .nextLine();
        System.out.println();

        System.out.println("=== Buku 2 ===");
        System.out.print("Judul         : " );
        String judul2 = input.nextLine();
        System.out.print("Penulis       : " );
        String penulis2 = input.nextLine();
        System.out.print("Tahun terbit  : " );
        int tahun2 = input.nextInt();
        System.out.println();

        buku buku1 = new buku(judul1, penulis1, tahun1);
        buku buku2 = new buku(judul2, penulis2, tahun2);  
        
        System.out.println();
        buku1.tampilkanInfo();
        System.out.println();
        buku2.tampilkanInfo();
 
        input.close();
    }
}
