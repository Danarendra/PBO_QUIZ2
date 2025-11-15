package Question2;

public class OrderDemo {
        public static void main(String[] args) {
        Order mail = new MailOrder();
        Order web = new WebOrder();
        Order wa = new WhatsappOrder();

        System.out.println("=== Order Confirmations ===");
        mail.confirmOrder();
        web.confirmOrder();
        wa.confirmOrder();

        System.out.println("\n=== Tracking Status ===");
        ((Trackable) mail).trackOrderStatus();
        ((Trackable) web).trackOrderStatus();

    }
}

