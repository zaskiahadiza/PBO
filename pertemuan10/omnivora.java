package pertemuan10;

public class omnivora extends hewan {
    public omnivora(String nama) {
        super(nama, "Tumbuhan dan Daging");
    }
    @Override 
    public void makan() {
        System.out.println(getNama() + " memakan " + jenisMakanan);
    }
    @Override 
    public void bergerak() {
        System.out.println(getNama() + " berjalan sambil mencari makanan.");
    }
}
