package pertemuan6;

public class tiket {
    private String jenis;
    private int harga;

    private static int jumlahJenisTiket = 0;

    public tiket(String jenis, int harga) {
        setJenis(jenis);
        setHarga(harga);
        jumlahJenisTiket++;
    }

    public static int getJumlahJenisTiket() {
        return jumlahJenisTiket;
    }

    public String getJenis() {
        return this.jenis;
    }

    public void setJenis(String jenis) {
        if (jenis != null && !jenis.isEmpty()) {
            this.jenis = jenis;
        } else {
            this.jenis = "-";
        }
    }

    public int getHarga() {
        return this.harga;
    }

    public void setHarga(int harga) {
        if (harga > 0) {
            this.harga = harga;
        } else {
            this.harga = 0;
        }
    }
}
