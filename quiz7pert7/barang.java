package quiz7pert7;

public class barang {
    private String kodeBarang;
    private String namaBarang;
    private int harga;
    private int stok;
 
    public barang(String kodeBarang, String namaBarang, int harga, int stok) {
        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.stok = stok;
    }
 
    public String getKodeBarang() {
        return kodeBarang;
    }
 
    public String getNamaBarang() {
        return namaBarang;
    }
 
    public int getHarga() {
        return harga;
    }
 
    public int getStok() {
        return stok;
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            stok = stok + jumlah;
            System.out.println("Stok berhasil ditambah. Stok sekarang: " + stok);
        } else {
            System.out.println("Jumlah tambah stok harus lebih dari 0");
        }
    }
 
    public boolean jualBarang(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah pembelian harus lebih dari 0");
            return false;
        } else if (jumlah > stok) {
            System.out.println("Jumlah melebihi stok. Stok tersedia: " + stok);
            return false;
        } else {
            stok = stok - jumlah;
            return true;
        }
    }
 
    public int hitungSubtotal(int jumlah) {
        return harga * jumlah;
    }
 
    public int hitungDiskon(int jumlah) {
        int subtotal = hitungSubtotal(jumlah);
        if (subtotal >= 500000) {
            return subtotal * 10 / 100;
        } else {
            return 0;
        }
    }
 
    public int hitungTotal(int jumlah) {
        return hitungSubtotal(jumlah) - hitungDiskon(jumlah);
    } 
}
