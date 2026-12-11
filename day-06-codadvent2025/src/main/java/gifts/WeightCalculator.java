package gifts;

import java.util.Arrays;

public class WeightCalculator {
    private WeightCalculator() {
        /* This utility class should not be instantiated */
    }

    public static double averageWeight(int[] listWeight) {
        int length = listWeight.length;
        if (length == 0) return 0.00;
        return Arrays.stream(listWeight).asDoubleStream().sum() / length;
    }
}