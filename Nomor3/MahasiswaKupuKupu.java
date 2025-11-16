package Nomor3;
 //3. SUBCLASS B: Mahasiswa Kupu-Kupu (Akademis/Rumahan)

public class MahasiswaKupuKupu extends Mahasiswa {

    public MahasiswaKupuKupu(String nama, String nim) {
        super(nama, nim);
    }

    @Override
    public void belajar() {
        System.out.println(this.nama + " belajar dengan rajin di perpustakaan sampai malam.");
    }

    // Method KHUSUS Anak Rumahan/Gamer
    public void pushRankGame() {
        System.out.println(this.nama + " langsung login game setelah sampai kosan.");
    }
}