package Question2;

public class MailOrder extends Order implements Trackable {

    @Override
    public void confirmOrder() {
        System.out.println("Mail Order confirmed on " + getOrderDate());
    }

    @Override
    public void trackOrderStatus() {
        System.out.println("Tracking mail order via postal tracking number...");
    }
}
