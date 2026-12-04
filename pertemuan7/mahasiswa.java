package pertemuan7;

public class mahasiswa {
    private String nim;
    private String nama;
    private int nilaiTugas;
    private int nilaiUTS;
    private int nilaiUAS;
 
    public mahasiswa(String nim, String nama, int nilaiTugas, int nilaiUTS, int nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(nilaiTugas);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    public String getNim() {
        return nim;
    }
 
    public String getNama() {
        return nama;
    }
 
    public int getNilaiTugas() {
        return nilaiTugas;
    }
 
    public int getNilaiUTS() {
        return nilaiUTS;
    }
 
    public int getNilaiUAS() {
        return nilaiUAS;
    }
 
    public void setNilaiTugas(int nilaiTugas) {
        if (nilaiTugas >= 0 && nilaiTugas <= 100) {
            this.nilaiTugas = nilaiTugas;
        } else {
            System.out.println("Nilai Tugas tidak valid");
        }
    }
 
    public void setNilaiUTS(int nilaiUTS) {
        if (nilaiUTS >= 0 && nilaiUTS <= 100) {
            this.nilaiUTS = nilaiUTS;
        } else {
            System.out.println("Nilai UTS tidak valid");
        }
    }
 
    public void setNilaiUAS(int nilaiUAS) {
        if (nilaiUAS >= 0 && nilaiUAS <= 100) {
            this.nilaiUAS = nilaiUAS;
        }else {
            System.out.println("Nilai UAS tidak valid");
        }
    }
 
    public double hitungNilaiAkhir() {
        return nilaiTugas * 0.3 + nilaiUTS * 0.3 + nilaiUAS * 0.4;
    }
 
    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
 
    public void tampilkanData() {
        System.out.println("=== HASIL PENILAIAN MAHASISWA ===");
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Nilai Tugas  : " + nilaiTugas);
        System.out.println("Nilai UTS    : " + nilaiUTS);
        System.out.println("Nilai UAS    : " + nilaiUAS);
        System.out.println();
        System.out.println("Nilai Akhir  : " + hitungNilaiAkhir());
        System.out.println("Status       : " + tentukanStatus());
    }     
}
