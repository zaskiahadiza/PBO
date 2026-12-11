package pertemuan11;

//Soal 1 — Tebak Output (try, catch, finally)
//Perhatikan potongan kode berikut. Tuliskan output lengkap yang akan muncul di console saat program dijalankan, lalu jelaskan singkat apakah baris "B" ikut tercetak atau tidak beserta alasannya.

public class latihan {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}


