package pertemuan6;

public class pemesanan {
    private String namaPembeli;
    private konser konser;
    private tiket tiket;
    private int jumlah;

    private static int jumlahPemesanan = 0;
    private static int totalPendapatan = 0;

    public pemesanan() {
        jumlahPemesanan++;
    }

    public static int getJumlahPemesanan() {
        return jumlahPemesanan;
    }

    public static int getTotalPendapatan() {
        return totalPendapatan;
    }

    public static void tampilRekap() {
        System.out.println("\n=== Rekap Semua Pemesanan (static) ===");
        System.out.println(" Jumlah objek pemesanan: " + jumlahPemesanan);
        System.out.println(" Total pendapatan: " + totalPendapatan);
    }

    public void setNamaPembeli(String namaPembeli) {
        if (namaPembeli != null && !namaPembeli.isEmpty()) {
            this.namaPembeli = namaPembeli;
        } else {
            this.namaPembeli = "Tanpa Nama";
        }
    }

    public void setKonser(konser konser) {
        this.konser = konser;
    }

    public void setTiket(tiket tiket) {
        this.tiket = tiket;
    }

    public void setJumlah(int jumlah) {
        if (jumlah > 0) {
            this.jumlah = jumlah;
        } else {
            this.jumlah = 0;
        }
    }

    public String getNamaPembeli() {
        return this.namaPembeli;
    }

    public konser getKonser() {
        return this.konser;
    }

    public tiket getTiket() {
        return this.tiket;
    }

    public int getJumlah() {
        return this.jumlah;
    }

    public int getTotal() {
        return this.tiket.getHarga() * this.jumlah;
    }

    public int getDiskon() {
        if (this.jumlah >= 10) {
            return getTotal() * 5 / 100;
        } else {
            return 0;
        }
    }

    public int getBayar() {
        return getTotal() - getDiskon();
    }

    public void buktiPemesanan() {
        System.out.println("\n=== Bukti Pemesanan ===");
        System.out.println(" Nama Pembeli: " + getNamaPembeli());
        System.out.println(" Pilihan konser: " + getKonser().getArtis());
        System.out.println(" Jenis tiket: " + getTiket().getJenis());
        System.out.println(" Jumlah tiket: " + getJumlah());
        System.out.println("------------------------------");
        System.out.println(" Total harga: " + getTotal());
        System.out.println(" Jumlah diskon: " + getDiskon());
        System.out.println(" Total bayar: " + getBayar());
        System.out.println("=== Pemesanan Selesai ===");
        totalPendapatan += getBayar();
    }  
}
