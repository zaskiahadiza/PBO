package quiz7pert7;

import java.util.Scanner;

public class mainMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA MAHASISWA ===");

        System.out.print("NIM          : ");
        String nim = input.nextLine();

        System.out.print("Nama         : ");
        String nama = input.nextLine();

        System.out.print("Nilai Tugas  : ");
        int nilaiTugas = input.nextInt();

        System.out.print("Nilai UTS    : ");
        int nilaiUTS = input.nextInt();

        System.out.print("Nilai UAS    : ");
        int nilaiUAS = input.nextInt();

        mahasiswa mainmahasiswa = new mahasiswa(nim, nama, nilaiTugas, nilaiUTS, nilaiUAS);

        System.out.println();
        mainmahasiswa.tampilkanData();

        input.close();
    }
}
