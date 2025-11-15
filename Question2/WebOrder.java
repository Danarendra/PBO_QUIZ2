package Question2;

public class WebOrder extends Order implements Trackable {

    @Override
    public void confirmOrder() {
        System.out.println("Web Order confirmed on " + getOrderDate());
    }

    @Override
    public void trackOrderStatus() {
        System.out.println("Tracking web order through online portal...");
    }
}