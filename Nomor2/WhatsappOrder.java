package Nomor2;

public class WhatsappOrder extends Order {
    private String nomorWA;

    public WhatsappOrder(String nomorWA) {
        super();
        this.nomorWA = nomorWA;
    }

    @Override
    public void konfirmasi() {
        System.out.println("WhatsappOrder dikonfirmasi. Kirim chat konfirmasi ke " + nomorWA);
    }
}