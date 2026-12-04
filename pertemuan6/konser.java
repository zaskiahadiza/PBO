package pertemuan6;

public class konser {
     private String artis;

    private static int jumlahKonser = 0;

    public konser(String artis) {
        this.artis = artis;
        jumlahKonser++;
    }

    public static int getJumlahKonser() {
        return jumlahKonser;
    }

    public String getArtis() {
        return this.artis;
    }

    public void setArtis(String artis) {
        if (artis != null && !artis.isEmpty()) {
            this.artis = artis;
        } else {
            this.artis = "-";
        }
    }
}
