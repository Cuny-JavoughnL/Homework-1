import java.util.Vector;

public class OrderManager {
    private Vector<Order> orders;

    public OrderManager() {
        this.orders = new Vector<>();
    }

    public void addOrder(Order order) {
        if (order == null) return;
        orders.add(order);
    }

    public Order findOrder(String orderId) {
        for (Order o : orders) {
            if (o.getOrderId().equals(orderId)) return o;
        }
        return null;
    }

    public Vector<Order> getOrdersByStatus(String status) {
        Vector<Order> res = new Vector<>();
        for (Order o : orders) {
            if (o.getOrderStatus().equals(status)) res.add(o);
        }
        return res;
    }

    public Vector<Order> getOrdersByCustomer(String customerName) {
        Vector<Order> res = new Vector<>();
        for (Order o : orders) {
            if (o.getCustomerName().equalsIgnoreCase(customerName)) res.add(o);
        }
        return res;
    }

    public double getTotalRevenue() {
        double sum = 0.0;
        for (Order o : orders) {
            if ("Delivered".equals(o.getOrderStatus())) {
                sum += o.calculateTotal();
            }
        }
        return sum;
    }

    public void cancelOrder(String orderId) {
        Order o = findOrder(orderId);
        if (o != null) {
            o.updateStatus("Cancelled");
        }
    }

    public void printAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("(no orders)");
            return;
        }
        for (Order o : orders) {
            o.printOrder();
            System.out.println("---");
        }
    }

    public Vector<Order> getPendingOrders() {
        return getOrdersByStatus("Pending");
    }

    public int getOrderCount() {
        return orders.size();
    }
}
