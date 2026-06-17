package de.cas.mse.exercise.chopper;

import java.util.List;

public class KarateChop {

    private final int NOT_FOUND = -1;

    public int chop(int target, List<Integer> sortedValues) {
        if (sortedValues == null || sortedValues.isEmpty()) {
            return NOT_FOUND;
        }
        
        int low = 0;
        int high = initHigh(sortedValues);

        while (keepSearching(low, high)) {
            int mid = midPosition(low, high);
            int midValue = sortedValues.get(mid);

            if (isTargetFound(midValue, target)) {
                return mid;
            }
            if (isInRightHalf(midValue, target)) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return NOT_FOUND;
    }

    private int initHigh(List<Integer> sortedValues) {
        return sortedValues.size() - 1;
    }

    private int midPosition(int low, int high) {
        return low + (high - low) / 2;
    }

    private boolean isTargetFound(int midValue, int target) {
        return midValue == target;
    }

    private boolean isInRightHalf(int midValue, int target) {
        return target > midValue;
    }

    private boolean keepSearching(int low, int high) {
        return low <= high;
    }
}
