package de.cas.mse.exercise.chopper;

import java.util.List;

public class IterativeChop implements KarateChop {
    @Override
    public int chop(int target, List<Integer> sortedValues) {
        int low = 0;
        int high = sortedValues.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midValue = sortedValues.get(mid);

            if (midValue == target) {
                return mid;
            }

            if (target > midValue) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return NOT_FOUND;
    }
}
