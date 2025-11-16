package Nomor3;
import java.util.ArrayList;

public class KampusLife {

    public static void main(String[] args) {

        ArrayList<Mahasiswa> daftarMhs = new ArrayList<>();

        daftarMhs.add(new MahasiswaKuraKura("Dina", "TI001"));
        daftarMhs.add(new MahasiswaKupuKupu("Budi", "TI002")); 
        daftarMhs.add(new MahasiswaKuraKura("Siti", "TI003")); 

        System.out.println("--- KEGIATAN SEHARI-HARI ---");
        

        for (Mahasiswa mhs : daftarMhs) {
            System.out.print(mhs.getNama() + ": ");
            mhs.belajar();
        }

        System.out.println("\n--- KEGIATAN SPESIFIK (WEEKEND) ---");
        
        for (Mahasiswa mhs : daftarMhs) {
            cekKegiatanWeekend(mhs);
        }
    }

    // 2. POLYMORPHIC ARGUMENTS
    public static void cekKegiatanWeekend(Mahasiswa mhs) {
        
        // 3. INSTANCEOF
        if (mhs instanceof MahasiswaKuraKura) {
            // 4. OBJECT CASTING (Downcasting)
            MahasiswaKuraKura aktivis = (MahasiswaKuraKura) mhs;
            
            System.out.print("[Aktivis] ");
            aktivis.buatProposal();

        } else if (mhs instanceof MahasiswaKupuKupu) {
            // Casting ke MahasiswaKupuKupu
            MahasiswaKupuKupu santuy = (MahasiswaKupuKupu) mhs;
            
            System.out.print("[Santuy]  ");
            santuy.pushRankGame();
        }
    }
}