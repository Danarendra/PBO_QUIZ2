package Question2;

public class WhatsappOrder extends Order {

    @Override
    public void confirmOrder() {
        System.out.println("Whatsapp Order confirmed via chat on " + getOrderDate());
    }
}