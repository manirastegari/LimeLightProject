package limelight;

import java.util.HashSet;
import java.util.Set;

public class TwoSum {
	public static boolean hasPairSum(int[] nums, int target) {
		Set<Integer> seen = new HashSet<>();
		for (int n : nums) {
			long needLong = (long) target - (long) n; // avoid int overflow
			int need = (int) needLong;
			if (seen.contains(need)) return true;
			seen.add(n);
		}
		return false;
	}
}
