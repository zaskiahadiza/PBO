package pertemuan8;

class fruits {
    String nama;
    int harga;

    void tampilkanBuah() {
        System.out.println("Nama Buah: " + nama);
        System.out.println("Harga: Rp" + harga);
    }
}

class Apel extends fruits {
    void tampilkanJenis() {
        System.out.println("Jenis: Apel");
    }
}

class Mangga extends fruits {
    void tampilkanJenis() {
        System.out.println("Jenis: Mangga");
    }
}

class mainfruits {
    public static void main(String[] args) {

        Apel a = new Apel();

        a.nama = "Apel Fuji";
        a.harga = 15000;

        System.out.println("=== BUAH APEL ===");
        a.tampilkanJenis();
        a.tampilkanBuah();

        Mangga m = new Mangga();

        m.nama = "Mangga Harum Manis";
        m.harga = 20000;

        System.out.println("\n=== BUAH MANGGA ===");
        m.tampilkanJenis();
        m.tampilkanBuah();
    }
}
