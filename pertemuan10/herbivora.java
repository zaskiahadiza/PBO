package pertemuan10;

public class herbivora extends hewan {

    public herbivora(String nama) {
        super(nama, "Tumbuhan");
    }
 
    @Override 
    public void makan() {
        System.out.println(getNama() + " memakan " + jenisMakanan);
    }

    @Override 
    public void bergerak() {
        System.out.println(getNama() + " berjalan sambil mencari merumput.");
    }
}