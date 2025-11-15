package Question2;

import java.time.LocalDate;
public abstract class Order {
    LocalDate orderDate;

    public Order() {
        this.orderDate = LocalDate.now();
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public abstract void confirmOrder();
}