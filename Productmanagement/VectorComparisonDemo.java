import java.util.ArrayList;
import java.util.Random;
import java.util.Vector;

public class VectorComparisonDemo {
    public static void main(String[] args) {
        final int N = 10_000;
        final int ACCESS = 1_000;

        Product[] products = new Product[N];
        for (int i = 0; i < N; i++) {
            products[i] = new Product("P" + i, "Product" + i, "Category" + (i % 5), i * 0.1, i % 100, "Supplier");
        }

        // Measure add time
        System.gc();
        sleepShort();
        long memBefore = usedMemory();

        long start = System.nanoTime();
        Vector<Product> vec = new Vector<>();
        for (Product p : products) vec.add(p);
        long vecAddTime = System.nanoTime() - start;
        long memAfterVec = usedMemory();

        System.gc();
        sleepShort();
        long memBeforeList = usedMemory();
        start = System.nanoTime();
        ArrayList<Product> arr = new ArrayList<>();
        for (Product p : products) arr.add(p);
        long arrAddTime = System.nanoTime() - start;
        long memAfterArr = usedMemory();

        // Random access
        Random rnd = new Random(12345);
        start = System.nanoTime();
        for (int i = 0; i < ACCESS; i++) {
            int idx = rnd.nextInt(N);
            Product p = vec.get(idx);
            if (p == null) throw new IllegalStateException();
        }
        long vecAccessTime = System.nanoTime() - start;

        rnd = new Random(12345);
        start = System.nanoTime();
        for (int i = 0; i < ACCESS; i++) {
            int idx = rnd.nextInt(N);
            Product p = arr.get(idx);
            if (p == null) throw new IllegalStateException();
        }
        long arrAccessTime = System.nanoTime() - start;

        // Approx memory usage
        long vecMemUsage = memAfterVec - memBefore;
        long arrMemUsage = memAfterArr - memBeforeList;

        System.out.println("Vector vs ArrayList Comparison Report");
        System.out.printf("Add %d items: Vector=%,d ns, ArrayList=%,d ns%n", N, vecAddTime, arrAddTime);
        System.out.printf("Access %d random: Vector=%,d ns, ArrayList=%,d ns%n", ACCESS, vecAccessTime, arrAccessTime);
        System.out.printf("Approx memory used by Vector add: %d bytes%n", vecMemUsage);
        System.out.printf("Approx memory used by ArrayList add: %d bytes%n", arrMemUsage);

        System.out.println();
        System.out.println("Summary:");
        System.out.println("- Vector is synchronized, may be slower under contention but safe for simple threaded use.");
        System.out.println("- ArrayList is generally faster and uses similar memory; prefer ArrayList in single-threaded contexts.");
        System.out.println("- Choose Vector only for legacy code or when you require built-in synchronization; otherwise use ArrayList and " +
                "Collections.synchronizedList(...) or explicit synchronization when needed.");
    }

    private static long usedMemory() {
        Runtime rt = Runtime.getRuntime();
        return rt.totalMemory() - rt.freeMemory();
    }

    private static void sleepShort() {
        try {
            Thread.sleep(50);
        } catch (InterruptedException ignored) {
        }
    }
}
