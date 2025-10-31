package hu.nitrowise.hwfitness.util;

import java.util.List;

import lombok.experimental.UtilityClass;

/**
 * Utility class for statistical helper methods.
 */
@UtilityClass
public class StatsUtils {

    /**
     * Calculate the median of a list of numbers.
     *
     * @param values list of numeric values
     * @return median value, or 0 if list is empty
     */
    public static double median(List<Double> values) {
        if (values == null || values.isEmpty()) {
            return 0.0;
        }
        values = values.stream().sorted().toList();
        int size = values.size();
        int middle = size / 2;
        if (size % 2 == 1) {
            return values.get(middle);
        } else {
            return (values.get(middle - 1) + values.get(middle)) / 2.0;
        }
    }
}
