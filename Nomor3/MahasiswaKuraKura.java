package Nomor3;
 //2. SUBCLASS A: Mahasiswa Kura-Kura (Aktivis)

public class MahasiswaKuraKura extends Mahasiswa {

    public MahasiswaKuraKura(String nama, String nim) {
        super(nama, nim);
    }

    @Override
    public void belajar() {
        System.out.println(this.nama + " belajar bentar, sisanya ngurusin proker organisasi.");
    }

    // Method KHUSUS Aktivis
    public void buatProposal() {
        System.out.println(this.nama + " sedang menyusun anggaran dana untuk event kampus.");
    }
}