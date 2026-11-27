package ProjekIndividu;

public class konser {
    private String artis;

    public konser(String artis) {
        this.artis = artis;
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
