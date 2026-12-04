package pertemuan10;

public class karnivora extends hewan {

    public karnivora(String nama) {
        super(nama, "Daging");
    }

    @Override
    public void makan() {
        System.out.println(getNama() + " memakan " + jenisMakanan);
    }

    @Override
    public void bergerak() {
        System.out.println(getNama() + " berlari mengejar mangsa.");
    }
}
