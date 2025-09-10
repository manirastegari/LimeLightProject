package limelight;

import java.util.HashSet;
import java.util.Set;

/**
 * Two-sum utility for determining if any two numbers in an array sum to a target.
 * 
 * @author Mani Rastegari
 */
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
