package Nomor2;

public class WebOrder extends Order implements IStatusTrackable {
    private String orderId;

    public WebOrder(String orderId) {
        super();
        this.orderId = orderId;
    }

    @Override
    public void konfirmasi() {
        System.out.println("WebOrder #" + orderId + " telah dikonfirmasi via email.");
    }

    @Override
    public String lacakStatus() {
        return "WebOrder #" + orderId + " Status: Menunggu pembayaran.";
    }
}