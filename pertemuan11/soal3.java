package pertemuan11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {   // yang spesifik dulu
                System.out.println("Harus berupa angka!");
                sc.nextLine();                     // buang input salah
            } catch (Exception e) {                // yang umum terakhir
                System.out.println("Terjadi error lain.");
                sc.nextLine();
            }
        }
    }
}

