package pertemuan6;

public class memorymanagement {
    
    public static void prosesPemesanan(pemesanan p) {
        System.out.println("Starting prosesPemesanan");
        System.out.println("prosesPemesanan calling cekHarga");
        cekHarga(p);
        System.out.println("prosesPemesanan calling cekDiskon");
        cekDiskon(p);
        System.out.println("Leaving prosesPemesanan");
    }

    public static void cekHarga(pemesanan p) {
        System.out.println("  Starting cekHarga");
        System.out.println("  Harga tiket: " + p.getTiket().getHarga());
        System.out.println("  Leaving cekHarga");
    }

    public static void cekDiskon(pemesanan p) {
        System.out.println("  Starting cekDiskon");
        System.out.println("  Diskon: " + p.getDiskon());
        System.out.println("  Leaving cekDiskon");
    }

    public static int hitungTotal(int harga, int jumlah) {
        int total = harga * jumlah;
        System.out.println("  [Frame hitungTotal] harga=" + harga
                + ", jumlah=" + jumlah + ", total=" + total);
        return total;
    }

    public static void tampilkanReferensi(pemesanan p) {
        System.out.println("  [Frame tampilkanReferensi] variabel p (stack) -> objek (heap)");
        System.out.println("  Alamat objek (identity hash): " + System.identityHashCode(p));
        System.out.println("  Nama pembeli di heap: " + p.getNamaPembeli());
    }

    public static void demo(pemesanan pesan) {
        System.out.println("\n========== DEMO MEMORY MANAGEMENT ==========");

        System.out.println("\n--- a. Calling Sequence ---");
        prosesPemesanan(pesan);

        System.out.println("\n--- b. Call Frame: Simple Variables ---");
        int harga = pesan.getTiket().getHarga();
        int jumlah = pesan.getJumlah();
        int hasil = hitungTotal(harga, jumlah);
        System.out.println("  Return value diterima demo: " + hasil);

        System.out.println("\n--- c. Call Frame: Reference Variables ---");
        pemesanan salinan = pesan;
        System.out.println("  pesan   -> " + System.identityHashCode(pesan));
        System.out.println("  salinan -> " + System.identityHashCode(salinan));
        System.out.println("  Sama objek di heap? " + (pesan == salinan));
        tampilkanReferensi(salinan);

        System.out.println("\n--- Memory Deallocation & Garbage Collection ---");
        System.out.println("  Frame method yang sudah selesai otomatis di-pop dari stack.");
        pemesanan sementara = new pemesanan();
        sementara.setNamaPembeli("Objek Sementara");
        System.out.println("  Objek sementara dibuat, total objek pemesanan: "
                + pemesanan.getJumlahPemesanan());
        sementara = null;
        System.gc();
        System.out.println("  Objek sementara sudah tidak direferensikan (siap di-garbage collect).");

        System.out.println("\n--- Static Space (Heap) ---");
        System.out.println("  Jumlah objek konser: " + konser.getJumlahKonser());
        System.out.println("  Jumlah objek tiket : " + tiket.getJumlahJenisTiket());
        pemesanan.tampilRekap();

        System.out.println("============================================");
    }   
}
