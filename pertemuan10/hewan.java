package pertemuan10;

public class hewan { 
    private String nama;
    protected String jenisMakanan;

    public hewan(String nama, String jenisMakanan) {
        this.nama = nama;
        this.jenisMakanan = jenisMakanan;
    }

    public String getNama() {
        return nama;
    }

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }

    public void bergerak() {
        System.out.println(nama + " bergerak.");
    }

    public void tampilkanInfo() {
        System.out.println("--------------------");
        System.out.println("Nama          : " + nama);
        System.out.println("Jenis Makanan : " + jenisMakanan);
        System.out.println("--------------------");
    }
}
