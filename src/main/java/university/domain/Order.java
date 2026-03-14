package university.domain;

import java.util.Arrays;
import java.util.Objects;

public class Order {
    private final long id;
    private final String email;
    private OrderItem[] items;
    private String status;
    private double totalAmount;

    public Order(long id, String email, OrderItem[] items) {
        this(id, email, items, "NEW");
    }

    public Order(long id, String email, OrderItem[] items, String status) {
        this.id = id;
        this.email = email;
        if (items == null) {
            this.items = new OrderItem[0];
        } else
            this.items = Arrays.copyOf(items, items.length);
        this.status = status;

        double sum = 0;
        if (this.items != null) {
            for (OrderItem item : this.items) {
                sum += item.getPrice();
            }
        }
        this.totalAmount = sum;
    }

    public OrderItem[] getItems() {
        if (items != null)
            return Arrays.copyOf(items, items.length);
        else
            return new OrderItem[0];
    }

    public long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Order order)) return false;
        return id == order.id && Objects.equals(email, order.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email);
    }
}

