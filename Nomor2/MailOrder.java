package Nomor2;

public class MailOrder extends Order implements IStatusTrackable {
    private String alamatPengiriman;

    public MailOrder(String alamat) {
        super();
        this.alamatPengiriman = alamat;
    }

    @Override
    public void konfirmasi() {
        System.out.println("MailOrder dikonfirmasi. Kirim ke: " + alamatPengiriman);
    }

    @Override
    public String lacakStatus() {
        return "MailOrder Status: Sedang dikemas untuk " + alamatPengiriman;
    }
}