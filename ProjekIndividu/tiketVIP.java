package ProjekIndividu;

// Subclass: tiketVIP mewarisi semua atribut dan method dari tiket
class tiketVIP extends tiket {
    public tiketVIP() {
        super("VIP", 500000, "Area depan, Meet & Greet, Merchandise");
    }

    // POLYMORPHISM: override tampilkanFasilitas() dengan versi khusus VIP
    @Override
    public void tampilkanFasilitas() {
        System.out.println("Fasilitas VIP: " + getFasilitas());
    }
}