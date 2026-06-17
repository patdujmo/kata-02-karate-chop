package de.cas.mse.exercise.chopper;

import java.util.List;

public interface KarateChop {
    int NOT_FOUND = -1;
	
	public int chop(int target, List<Integer> sortedValues);
	
}
