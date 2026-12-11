**LATIHAN**
**SOAL 1**
HASIL OUTPUTNYA
A
C
D
E
Tulisan B tidak tercetak karena terjadi kesalahan ArrayIndexOutOfBoundsException ketika program mencoba mengakses angka[3]. Exception tersebut terjadi karena array hanya memiliki 3 elemen dengan index 0, 1, dan 2, sehingga index 3 tidak tersedia. Akibatnya, program langsung berpindah ke blok catch (ArrayIndexOutOfBoundsException e) untuk menangani kesalahan tersebut. Jadi, perintah untuk menampilkan B tidak sempat dijalankan karena program sudah keluar dari blok try.
Penjelasan:
1. A muncul karena perintah menampilkan A dijalankan terlebih dahulu.
2. B tidak muncul karena angka[3] tidak tersedia, sehingga terjadi ArrayIndexOutOfBoundsException.
3. C muncul karena exception ditangani oleh blok catch.
4. D muncul karena blok finally tetap dijalankan meskipun terjadi exception.
5. E muncul karena program melanjutkan perintah setelah blok try-catch-finally selesai.

**SOAL 2**
1. ArithmeticException
Terjadi karena program mencoba melakukan pembagian 15 / 0. Dalam Java, bilangan tidak dapat dibagi dengan nol.

2. NullPointerException
Terjadi karena variabel nama memiliki nilai null, tetapi program mencoba menggunakan method length() untuk menghitung panjang teks tersebut.

3. NumberFormatException
Terjadi karena program mencoba mengubah teks "sepuluh" menjadi tipe data int, padahal teks tersebut bukan angka yang bisa dikonversi menjadi bilangan bulat.

4. ArrayIndexOutOfBoundsException
Terjadi karena program mencoba mengakses data[5], sedangkan array hanya memiliki dua elemen dengan index 0 dan 1. Jadi, index 5 berada di luar batas array.

**SOAL 3**
1. Kesalahan pertama: Urutan blok catch tidak tepat.

Blok catch (Exception e) ditulis sebelum catch (InputMismatchException e). Hal ini menyebabkan InputMismatchException tidak dapat ditangani secara khusus karena sudah ditangkap oleh Exception yang lebih umum.

Perbaikan: Letakkan catch (InputMismatchException e) terlebih dahulu, kemudian catch (Exception e) jika masih diperlukan.

2. Kesalahan kedua: Tidak menggunakan sc.nextLine() setelah input salah.

Ketika pengguna memasukkan huruf, program mengalami InputMismatchException. Sisa input yang salah masih tersimpan di dalam Scanner sehingga dapat menyebabkan kesalahan berulang saat program mencoba membaca input lagi.

Perbaikan: Tambahkan sc.nextLine() di dalam blok catch untuk membersihkan sisa input yang salah.

Source code yang sudah diperbaiki:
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

**SOAL 4**
package pertemuan11;

public class soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        } else if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        } else {
            System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
        }
    }

    public static void main(String[] args) {

        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            tarikSaldo(50000, 0);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            tarikSaldo(50000, 20000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}   

Hasil outputnya:
Error: Saldo tidak mencukupi
Error: Jumlah penarikan harus lebih dari 0
Penarikan berhasil. Sisa saldo: 30000

**SOAL 5**
Source code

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
                break;                       // berhasil, keluar dari loop
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa bilangan bulat!");
                sc.nextLine();               // buang input salah
            } catch (ArithmeticException e) {
                System.out.println("b tidak boleh 0!");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }
    }
}

Hasil Output:
Masukkan a: d
Input harus berupa bilangan bulat!
--- Proses pengecekan selesai ---
Masukkan a: 10
Masukkan b: 0
b tidak boleh 0!
--- Proses pengecekan selesai ---
Masukkan a: 15
Masukkan b: 3
Hasil: 5
--- Proses pengecekan selesai ---

Penjelasan
1. while (true) digunakan agar program terus mengulang proses input sampai pembagian berhasil.
2. try digunakan untuk menerima dua bilangan dan melakukan pembagian.
3. InputMismatchException menangani kesalahan jika pengguna memasukkan selain bilangan bulat.
4. sc.nextLine() digunakan untuk membersihkan input yang salah agar pengguna bisa mencoba kembali.
5. ArithmeticException menangani kesalahan jika bilangan kedua (b) bernilai 0.
6. break digunakan untuk menghentikan perulangan jika pembagian berhasil.
7. finally tetap dijalankan setiap kali proses pengecekan selesai, baik terjadi kesalahan maupun tidak.
