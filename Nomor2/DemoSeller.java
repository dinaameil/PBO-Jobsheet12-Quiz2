package Nomor2;

import java.util.ArrayList;
import java.util.List;

public class DemoSeller {
    public static void main(String[] args) {
        MailOrder order1 = new MailOrder("Jl. Soekarno Hatta No. 9");
        WebOrder order2 = new WebOrder("WEB-001");
        WhatsappOrder order3 = new WhatsappOrder("08123456789");

        System.out.println("--- Konfirmasi Order ---");
        order1.konfirmasi();
        order2.konfirmasi();
        order3.konfirmasi();

        System.out.println("\n--- Pelacakan Status ---");
        System.out.println(order1.lacakStatus());
        System.out.println(order2.lacakStatus());

        List<Order> semuaOrder = new ArrayList<>();
        semuaOrder.add(order1);
        semuaOrder.add(order2);
        semuaOrder.add(order3);

        System.out.println("\n--- Melacak semua order yang BISA dilacak ---");
        for (Order ord : semuaOrder) {
            if (ord instanceof IStatusTrackable) {
                IStatusTrackable orderTerkini = (IStatusTrackable) ord;
                System.out.println("Lacak: " + orderTerkini.lacakStatus());
            }
        }
    }
}