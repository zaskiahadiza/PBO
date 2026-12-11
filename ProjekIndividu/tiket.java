package ProjekIndividu;

// Superclass (kelas induk) untuk semua jenis tiket
class tiket {
    private String jenis;
    private int harga;
    private String fasilitas;

    public tiket(String jenis, int harga, String fasilitas){
        setJenis(jenis);
        setHarga(harga);
        setFasilitas(fasilitas);
    }

    public String getJenis(){
        return this.jenis;
    }

    public void setJenis(String jenis) {
        if (jenis != null && !jenis.isEmpty()) {
            this.jenis = jenis;
        } else {
            this.jenis = "-";
        }
    }
    
    public int getHarga(){
        return this.harga;
    }

    public void setHarga(int harga) {
        if (harga > 0) {
            this.harga = harga;
        } else {
            this.harga = 0;
        }
    }

    public String getFasilitas() {
        return this.fasilitas;
    }

    public void setFasilitas(String fasilitas) {
        if (fasilitas != null && !fasilitas.isEmpty()) {
            this.fasilitas = fasilitas;
        } else {
            this.fasilitas = "-";
        }
    }

    // POLYMORPHISM: method ini namanya sama di semua tiket,
    // tapi isinya akan diganti (di-override) oleh tiketVIP dan tiketReguler
    public void tampilkanFasilitas() {
        System.out.println("Fasilitas: " + getFasilitas());
    }
}