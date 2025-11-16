package Nomor3;

 //1. SUPERCLASS
 //Kelas abstrak Mahasiswa. Semua tipe mahasiswa pasti punya method 'belajar'.

public abstract class Mahasiswa {
    protected String nama;
    protected String nim;

    public Mahasiswa(String nama, String nim) {
        this.nama = nama;
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public abstract void belajar();
}