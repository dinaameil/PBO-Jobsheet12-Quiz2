package Nomor2;

import java.util.Date;

public abstract class Order {
    protected Date tanggalOrder;

    public Order() {
        this.tanggalOrder = new Date(); 
    }

    public Date getTanggalOrder() {
        return tanggalOrder;
    }

    public abstract void konfirmasi();
}