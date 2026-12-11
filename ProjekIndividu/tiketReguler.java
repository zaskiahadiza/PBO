package ProjekIndividu;

// Subclass: tiketReguler mewarisi semua atribut dan method dari tiket
class tiketReguler extends tiket {
    public tiketReguler() {
        super("Reguler", 300000, "Area standar");
    }

    // POLYMORPHISM: override tampilkanFasilitas() dengan versi khusus Reguler
    @Override
    public void tampilkanFasilitas() {
        System.out.println("Fasilitas Reguler: " + getFasilitas());
    }
}

