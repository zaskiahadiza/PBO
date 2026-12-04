package ProjekIndividu;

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
}
