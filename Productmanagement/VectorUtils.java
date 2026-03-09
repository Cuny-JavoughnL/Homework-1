import java.util.Vector;
import java.util.function.Predicate;

public class VectorUtils {

    public static <T> void swap(Vector<T> vec, int index1, int index2) {
        if (vec == null) throw new IllegalArgumentException("vec cannot be null");
        int size = vec.size();
        if (index1 < 0 || index1 >= size || index2 < 0 || index2 >= size)
            throw new IndexOutOfBoundsException("Index out of range");
        T tmp = vec.get(index1);
        vec.set(index1, vec.get(index2));
        vec.set(index2, tmp);
    }

    public static <T extends Comparable<T>> T findMax(Vector<T> vec) {
        if (vec == null || vec.isEmpty()) return null;
        T max = vec.get(0);
        for (int i = 1; i < vec.size(); i++) {
            T cur = vec.get(i);
            if (cur.compareTo(max) > 0) max = cur;
        }
        return max;
    }

    public static <T> int countMatches(Vector<T> vec, T target) {
        if (vec == null) return 0;
        int count = 0;
        for (T t : vec) {
            if (t == null) {
                if (target == null) count++;
            } else if (t.equals(target)) count++;
        }
        return count;
    }

    public static <T> Vector<T> filter(Vector<T> vec, Predicate<T> condition) {
        Vector<T> res = new Vector<>();
        if (vec == null || condition == null) return res;
        for (T t : vec) {
            if (condition.test(t)) res.add(t);
        }
        return res;
    }

    public static <T extends Number> double sumNumbers(Vector<T> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0.0;
        double sum = 0.0;
        for (Number n : numbers) {
            if (n != null) sum += n.doubleValue();
        }
        return sum;
    }

    public static <T extends Number> double averageNumbers(Vector<T> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0.0;
        double sum = sumNumbers(numbers);
        return sum / numbers.size();
    }
}
