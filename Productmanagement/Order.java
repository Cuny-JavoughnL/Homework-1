import java.util.Vector;

public class Order {
    private String orderId;
    private String customerName;
    private String orderDate; // YYYY-MM-DD
    private Vector<OrderItem> items;
    private String orderStatus; // Pending, Processing, Shipped, Delivered, Cancelled

    public Order(String orderId, String customerName, String orderDate) {
        if (orderId == null || orderId.trim().isEmpty())
            throw new IllegalArgumentException("orderId cannot be null or empty");
        this.orderId = orderId;
        this.customerName = customerName == null ? "" : customerName;
        this.orderDate = orderDate == null ? "" : orderDate;
        this.items = new Vector<>();
        this.orderStatus = "Pending";
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName == null ? "" : customerName;
    }

    public String getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(String orderDate) {
        this.orderDate = orderDate == null ? "" : orderDate;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void updateStatus(String newStatus) {
        if (newStatus == null) throw new IllegalArgumentException("status cannot be null");
        switch (newStatus) {
            case "Pending":
            case "Processing":
            case "Shipped":
            case "Delivered":
            case "Cancelled":
                this.orderStatus = newStatus;
                break;
            default:
                throw new IllegalArgumentException("Invalid order status: " + newStatus);
        }
    }

    public void addItem(OrderItem item) {
        if (item == null) return;
        items.add(item);
    }

    public boolean removeItem(String productId) {
        for (int i = 0; i < items.size(); i++) {
            OrderItem it = items.get(i);
            if (it.getProductId().equals(productId)) {
                items.remove(i);
                return true;
            }
        }
        return false;
    }

    public OrderItem findItem(String productId) {
        for (OrderItem it : items) {
            if (it.getProductId().equals(productId)) return it;
        }
        return null;
    }

    public double calculateTotal() {
        double total = 0.0;
        for (OrderItem it : items) {
            it.calculateSubtotal();
            total += it.getSubtotal();
        }
        return total;
    }

    public int getTotalItems() {
        int sum = 0;
        for (OrderItem it : items) {
            sum += it.getQuantity();
        }
        return sum;
    }

    public void printOrder() {
        System.out.println("Order ID: " + orderId + " | Customer: " + customerName + " | Date: " + orderDate + " | Status: " + orderStatus);
        System.out.println("Items:");
        if (items.isEmpty()) {
            System.out.println("  (no items)");
        } else {
            for (OrderItem it : items) {
                System.out.println("  " + it.toString());
            }
            System.out.printf("Total items: %d | Order total: $%.2f\n", getTotalItems(), calculateTotal());
        }
    }

    public Vector<OrderItem> getItems() {
        return new Vector<>(items);
    }
}
