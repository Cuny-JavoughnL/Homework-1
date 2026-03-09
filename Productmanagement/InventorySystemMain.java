import java.util.Scanner;
import java.util.Vector;

public class InventorySystemMain {
    public static void main(String[] args) {
        ProductInventory inventory = new ProductInventory();
        OrderManager orderManager = new OrderManager();

        seedSampleData(inventory, orderManager);

        // Run quick automated tests
        runTests();

        // Start interactive menu
        runMenu(inventory, orderManager);
    }

    private static void seedSampleData(ProductInventory inventory, OrderManager orderManager) {
        // Add sample products
        inventory.addProduct(new Product("P001", "Widget", "Gadgets", 9.99, 50, "Acme"));
        inventory.addProduct(new Product("P002", "Gizmo", "Gadgets", 19.95, 20, "Acme"));
        inventory.addProduct(new Product("P003", "Sprocket", "Hardware", 2.50, 200, "PartsCo"));
        inventory.addProduct(new Product("P004", "Nail Pack", "Hardware", 1.25, 0, "PartsCo"));

        // Create sample orders
        Order o1 = new Order("O1001", "Alice", "2026-02-19");
        o1.addItem(new OrderItem("P001", "Widget", 2, 9.99));
        o1.addItem(new OrderItem("P003", "Sprocket", 10, 2.50));
        orderManager.addOrder(o1);

        Order o2 = new Order("O1002", "Bob", "2026-02-18");
        o2.addItem(new OrderItem("P002", "Gizmo", 1, 19.95));
        o2.updateStatus("Processing");
        orderManager.addOrder(o2);
    }

    private static void runMenu(ProductInventory inventory, OrderManager orderManager) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": // Add Product
                    addProductInteractive(scanner, inventory);
                    break;
                case "2": // Remove Product
                    System.out.print("Product ID to remove: ");
                    String rid = scanner.nextLine().trim();
                    boolean removed = inventory.removeProduct(rid);
                    System.out.println(removed ? "Removed." : "Not found.");
                    break;
                case "3": // Find Product
                    System.out.print("Product ID to find: ");
                    String fid = scanner.nextLine().trim();
                    Product p = inventory.findProduct(fid);
                    System.out.println(p == null ? "Not found." : p);
                    break;
                case "4": // List All
                    inventory.printAllProducts();
                    break;
                case "5": // Create Order
                    createOrderInteractive(scanner, inventory, orderManager);
                    break;
                case "6": // View Orders
                    orderManager.printAllOrders();
                    break;
                case "7": // Process Order
                    processOrderInteractive(scanner, inventory, orderManager);
                    break;
                case "8": // Generate Reports
                    generateReports(inventory, orderManager);
                    break;
                case "9": // Exit
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
            System.out.println();
        }
        scanner.close();
        System.out.println("Exiting Inventory System.");
    }

    private static void printMenu() {
        System.out.println("Menu:");
        System.out.println("1. Add Product");
        System.out.println("2. Remove Product");
        System.out.println("3. Find Product");
        System.out.println("4. List All Products");
        System.out.println("5. Create Order");
        System.out.println("6. View Orders");
        System.out.println("7. Process Order");
        System.out.println("8. Generate Reports");
        System.out.println("9. Exit");
    }

    private static void addProductInteractive(Scanner scanner, ProductInventory inventory) {
        try {
            System.out.print("Product ID: ");
            String id = scanner.nextLine().trim();
            System.out.print("Name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Category: ");
            String category = scanner.nextLine().trim();
            System.out.print("Price: ");
            double price = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Qty: ");
            int qty = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Supplier: ");
            String supplier = scanner.nextLine().trim();
            Product p = new Product(id, name, category, price, qty, supplier);
            inventory.addProduct(p);
            System.out.println("Product added.");
        } catch (Exception e) {
            System.out.println("Error adding product: " + e.getMessage());
        }
    }

    private static void createOrderInteractive(Scanner scanner, ProductInventory inventory, OrderManager orderManager) {
        try {
            System.out.print("Order ID: ");
            String oid = scanner.nextLine().trim();
            System.out.print("Customer name: ");
            String cname = scanner.nextLine().trim();
            System.out.print("Date (YYYY-MM-DD): ");
            String date = scanner.nextLine().trim();
            Order o = new Order(oid, cname, date);
            boolean adding = true;
            while (adding) {
                System.out.print("Add item? (y/n): ");
                String yn = scanner.nextLine().trim();
                if (!yn.equalsIgnoreCase("y")) break;
                System.out.print("Product ID: ");
                String pid = scanner.nextLine().trim();
                Product p = inventory.findProduct(pid);
                if (p == null) {
                    System.out.println("Product not found in inventory.");
                    continue;
                }
                System.out.print("Quantity: ");
                int q = Integer.parseInt(scanner.nextLine().trim());
                if (q <= 0) { System.out.println("Quantity must be positive."); continue; }
                o.addItem(new OrderItem(pid, p.getName(), q, p.getPrice()));
                // Optionally update inventory stock
                try { inventory.updateStock(pid, -q); } catch (Exception ex) { System.out.println("Stock update: " + ex.getMessage()); }
            }
            orderManager.addOrder(o);
            System.out.println("Order created.");
        } catch (Exception e) {
            System.out.println("Error creating order: " + e.getMessage());
        }
    }

    private static void processOrderInteractive(Scanner scanner, ProductInventory inventory, OrderManager orderManager) {
        System.out.print("Order ID to process: ");
        String oid = scanner.nextLine().trim();
        Order o = orderManager.findOrder(oid);
        if (o == null) {
            System.out.println("Order not found.");
            return;
        }
        System.out.println("Current status: " + o.getOrderStatus());
        System.out.print("New status (Processing/Shipped/Delivered/Cancelled): ");
        String ns = scanner.nextLine().trim();
        try {
            o.updateStatus(ns);
            System.out.println("Status updated.");
        } catch (Exception e) {
            System.out.println("Invalid status: " + e.getMessage());
        }
    }

    private static void generateReports(ProductInventory inventory, OrderManager orderManager) {
        System.out.println("--- Inventory Report ---");
        inventory.printAllProducts();
        System.out.printf("Total inventory value: $%.2f%n", inventory.getTotalInventoryValue());
        System.out.println("Low stock (threshold 5):");
        Vector<Product> low = inventory.getLowStockProducts(5);
        for (Product p : low) System.out.println("  " + p);
        System.out.println();

        System.out.println("--- Orders Report ---");
        orderManager.printAllOrders();
        System.out.printf("Total delivered revenue: $%.2f%n", orderManager.getTotalRevenue());
        System.out.println();

        System.out.println("--- Capacity / Vector Report ---");
        inventory.printCapacityReport();
        inventory.ensureCapacity(100);
        System.out.println("After ensureCapacity(100):");
        inventory.printCapacityInfo();
        inventory.optimizeCapacity();
        System.out.println("After optimizeCapacity():");
        inventory.printCapacityInfo();

        System.out.println("--- Generic Utilities Demo ---");
        GenericContainer<String> gc = new GenericContainer<>();
        gc.add("alpha"); gc.add("beta");
        System.out.println("GenericContainer contains alpha: " + gc.contains("alpha"));

        System.out.println("--- VectorUtils Demo ---");
        Vector<Product> snapshot = new Vector<>();
        snapshot.addAll(inventory.getProductsByCategory("Gadgets"));
        System.out.println("Before swap: " + snapshot);
        if (snapshot.size() >= 2) {
            VectorUtils.swap(snapshot, 0, 1);
            System.out.println("After swap: " + snapshot);
        }
        Product maxP = VectorUtils.findMax(snapshot);
        System.out.println("Max product (by productId): " + maxP);
    }

    // Simple test suite exercising required features and edge cases
    private static void runTests() {
        System.out.println("Running quick tests...");
        testVectorUtils();
        testGenericContainer();
        testCapacityManagement();
        System.out.println("Tests complete.\n");
    }

    private static void testVectorUtils() {
        Vector<Integer> v = new Vector<>();
        // Edge: empty
        assert VectorUtils.findMax(v) == null;
        v.add(5); v.add(10); v.add(3);
        assert VectorUtils.findMax(v) == 10;
        assert VectorUtils.countMatches(v, 5) == 1;
        try {
            VectorUtils.swap(v, 0, 5);
            assert false : "Expected IndexOutOfBoundsException";
        } catch (IndexOutOfBoundsException ex) { /* expected */ }
    }

    private static void testGenericContainer() {
        GenericContainer<String> gc = new GenericContainer<>();
        gc.add("x"); gc.add("y");
        assert gc.size() == 2;
        assert gc.contains("y");
        gc.remove("x");
        assert gc.size() == 1;
        gc.clear();
        assert gc.size() == 0;
    }

    private static void testCapacityManagement() {
        ProductInventory pi = new ProductInventory(2);
        pi.addProduct(new Product("T1","A","C",1.0,1,"s"));
        pi.addProduct(new Product("T2","B","C",1.0,1,"s"));
        // ensure capacity expands without error
        pi.ensureCapacity(50);
        pi.printCapacityInfo();
        pi.optimizeCapacity();
        pi.printCapacityInfo();
    }
}
