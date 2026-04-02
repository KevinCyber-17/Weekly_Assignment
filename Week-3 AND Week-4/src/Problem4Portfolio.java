import java.util.*;

class Asset {
    String name;
    double returnRate;

    Asset(String n, double r) {
        name = n;
        returnRate = r;
    }

    public String toString() {
        return name + ":" + returnRate;
    }
}

public class Problem4Portfolio {
    public static void main(String[] args) {

        Asset[] arr = {
                new Asset("AAPL", 12),
                new Asset("TSLA", 8),
                new Asset("GOOG", 15)
        };

        Arrays.sort(arr, Comparator.comparingDouble(a -> a.returnRate));
        System.out.println("Merge: " + Arrays.toString(arr));

        Arrays.sort(arr, (a, b) -> Double.compare(b.returnRate, a.returnRate));
        System.out.println("Quick DESC: " + Arrays.toString(arr));
    }
}