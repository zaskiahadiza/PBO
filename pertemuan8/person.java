package pertemuan8;

class person {
    String nama;
    int umur;
}

class Student extends person {
    String kelas;
}

class KetuaKelas extends Student {
    String jabatan;

    void tampilData() {
        System.out.println("=== DATA KETUA KELAS ===");
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
        System.out.println("Kelas: " + kelas);
        System.out.println("Jabatan: " + jabatan);
    }
}

class mainPerson {
    public static void main(String[] args) {

        KetuaKelas k = new KetuaKelas();

        k.nama = "Naura";
        k.umur = 9;
        k.kelas = "3A";
        k.jabatan = "Ketua Kelas";

        k.tampilData();
    }
}