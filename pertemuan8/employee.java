package pertemuan8;

class employee {
    int gapok = 7000000;

    void tampilGajiPokok() {
        System.out.println("Gaji Pokok: Rp" + gapok);
    }
}

class manager extends employee {
    int tunjangan = 900000;

    void hitungGaji() {
        int total = gapok + tunjangan;

        tampilGajiPokok();
        System.out.println("Tunjangan: Rp" + tunjangan);
        System.out.println("Total Gaji Manager: Rp" + total);
    }
}

class kasir extends employee {
    int gajibonus = 450000;

    void hitungGaji() {
        int total = gapok + gajibonus;

        tampilGajiPokok();
        System.out.println("Bonus: Rp" + gajibonus);
        System.out.println("Total Gaji Kasir: Rp" + total);
    }
}

class mainEmployee {
    public static void main(String[] args) {
        manager m = new manager();
        kasir k = new kasir();

        System.out.println("=== DATA GAJI MANAGER PT.NUSANTARA ===");
        m.hitungGaji();

        System.out.println();

        System.out.println("=== DATA GAJI KASIR PT.NUSANTARA ===");
        k.hitungGaji();
    }
}
