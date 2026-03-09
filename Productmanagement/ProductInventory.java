import java.util.NoSuchElementException;
import java.util.Vector;
import java.util.Enumeration;

public class ProductInventory {
    private Vector<Product> products;

    public ProductInventory() {
        this.products = new Vector<>();
    }

    public ProductInventory(int initialCapacity) {
        if (initialCapacity < 0) throw new IllegalArgumentException("initialCapacity cannot be negative");
        this.products = new Vector<>(initialCapacity);
    }

    public void addProduct(Product product) {
        if (product == null) throw new IllegalArgumentException("product cannot be null");
        if (findProduct(product.getProductId()) != null) {
            throw new IllegalArgumentException("Product with ID already exists: " + product.getProductId());
        }
        products.add(product);
    }

    public boolean removeProduct(String productId) {
        if (productId == null) return false;
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            if (productId.equals(p.getProductId())) {
                products.remove(i);
                return true;
            }
        }
        return false;
    }

    public Product findProduct(String productId) {
        if (productId == null) return null;
        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            if (productId.equals(p.getProductId())) return p;
        }
        return null;
    }

    public Vector<Product> getProductsByCategory(String category) {
        Vector<Product> result = new Vector<>();
        if (category == null) return result;
        for (Product p : products) {
            if (category.equalsIgnoreCase(p.getCategory())) result.add(p);
        }
        return result;
    }

    public Vector<Product> getLowStockProducts(int threshold) {
        if (threshold < 0) throw new IllegalArgumentException("threshold cannot be negative");
        Vector<Product> result = new Vector<>();
        for (Product p : products) {
            if (p.getQuantityInStock() < threshold) result.add(p);
        }
        return result;
    }

    public double getTotalInventoryValue() {
        double total = 0.0;
        for (Product p : products) {
            total += p.getPrice() * p.getQuantityInStock();
        }
        return total;
    }

    public void updateStock(String productId, int quantityChange) {
        Product p = findProduct(productId);
        if (p == null) throw new NoSuchElementException("Product not found: " + productId);
        int newQty = p.getQuantityInStock() + quantityChange;
        if (newQty < 0) throw new IllegalArgumentException("Resulting stock cannot be negative");
        p.setQuantityInStock(newQty);
    }

    public void printAllProducts() {
        if (products.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }
        System.out.printf("%-12s | %-20s | %-12s | %-8s | %-6s | %-15s%n", "ProductID", "Name", "Category", "Price", "Qty", "Supplier");
        System.out.println("-------------------------------------------------------------------------------");
        for (Product p : products) {
            System.out.printf("%-12s | %-20s | %-12s | $%7.2f | %-6d | %-15s%n",
                    p.getProductId(), p.getName(), p.getCategory(), p.getPrice(), p.getQuantityInStock(), p.getSupplier());
        }
    }

    public int getTotalProducts() {
        return products.size();
    }

    public void printCapacityInfo() {
        System.out.println("Size: " + products.size() + ", Capacity: " + products.capacity());
    }

    public void optimizeCapacity() {
        products.trimToSize();
    }

    public void ensureCapacity(int minCapacity) {
        if (minCapacity < 0) throw new IllegalArgumentException("minCapacity cannot be negative");
        products.ensureCapacity(minCapacity);
    }

    public void printCapacityReport() {
        int size = products.size();
        int capacity = products.capacity();
        double utilization = capacity == 0 ? 0.0 : (100.0 * size / capacity);
        int canAdd = capacity - size;
        System.out.println("Capacity Report:");
        System.out.println("Current size: " + size);
        System.out.println("Current capacity: " + capacity);
        System.out.printf("Capacity utilization: %.2f%%%n", utilization);
        System.out.println("Elements that can be added before resize: " + canAdd);
    }

    public void printProductsUsingEnumeration() {
        // Enumeration is a legacy cursor-style interface from older versions of Java.
        // It predates Iterator; prefer Iterator (or enhanced for-loop) in new code because
        // Iterator supports removal and has clearer semantics. Enumeration may still be
        // encountered when interfacing with legacy APIs.
        Enumeration<Product> e = products.elements();
        while (e.hasMoreElements()) {
            Product p = e.nextElement();
            System.out.println(p);
        }
    }
}
