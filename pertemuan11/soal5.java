package pertemuan11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            try {
                System.out.print("Masukkan a: ");
                int a = sc.nextInt();
                System.out.print("Masukkan b: ");
                int b = sc.nextInt();
                System.out.println("Hasil: " + (a / b));
                break;                       
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat!");
                sc.nextLine();              
            } catch (ArithmeticException e) {
                System.out.println("b tidak boleh 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }
    }
}

