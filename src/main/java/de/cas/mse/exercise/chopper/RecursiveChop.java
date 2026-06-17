package de.cas.mse.exercise.chopper;

import java.util.List;

public class RecursiveChop implements KarateChop {

    @Override
    public int chop(int target, List<Integer> sortedValues) {
        return chopRecursive(target, sortedValues, 0, sortedValues.size() - 1);
    }

    private int chopRecursive(int target, List<Integer> sortedValues, int low, int high) {
        if (low > high) {
            return NOT_FOUND;
        }

        int mid = low + (high - low) / 2;
        int midValue = sortedValues.get(mid);

        if (midValue == target) {
            return mid;
        }

        if (target > midValue) {
            return chopRecursive(target, sortedValues, mid + 1, high);
        }

        return chopRecursive(target, sortedValues, low, mid - 1);
    }
}
