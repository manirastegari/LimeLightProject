package limelight;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Utility methods for Interesting Monitoring Windows (IMWs).
 * IMW: maximal contiguous subarray with no nulls.
 * 
 * @author Mani Rastegari
 */
public class IMWUtils {
	public static List<Integer> maxSum(List<Integer> input) {
		if (input == null || input.isEmpty()) return Collections.emptyList();
		int bestStart = -1, bestEnd = -1; // inclusive indices
		long bestSum = Long.MIN_VALUE;
		int bestLen = -1;

		int start = 0;
		while (start < input.size()) {
			while (start < input.size() && input.get(start) == null) start++;
			if (start >= input.size()) break;
			int end = start;
			long sum = 0;
			while (end < input.size() && input.get(end) != null) {
				sum += input.get(end);
				end++;
			}
			int len = end - start;
			if (len > 0) {
				if (sum > bestSum || (sum == bestSum && (len > bestLen))) {
					bestSum = sum;
					bestLen = len;
					bestStart = start;
					bestEnd = end - 1;
				}
			}
			start = end + 1; // skip the null separator
		}

		if (bestStart == -1) return Collections.emptyList();
		return new ArrayList<>(input.subList(bestStart, bestEnd + 1));
	}

	public static List<Integer> minAvg(List<Integer> input) {
		if (input == null || input.isEmpty()) return Collections.emptyList();
		int bestStart = -1, bestEnd = -1; // inclusive
		long bestSum = 0;
		int bestLen = 0;

		int start = 0;
		while (start < input.size()) {
			while (start < input.size() && input.get(start) == null) start++;
			if (start >= input.size()) break;
			int end = start;
			long sum = 0;
			while (end < input.size() && input.get(end) != null) {
				sum += input.get(end);
				end++;
			}
			int len = end - start;
			if (len > 0) {
				if (bestLen == 0) {
					bestSum = sum;
					bestLen = len;
					bestStart = start;
					bestEnd = end - 1;
				} else {
					// compare averages without floating point: sum/len < bestSum/bestLen  <=> sum*bestLen < bestSum*len
					long left = sum * (long) bestLen;
					long right = bestSum * (long) len;
					if (left < right) {
						bestSum = sum;
						bestLen = len;
						bestStart = start;
						bestEnd = end - 1;
					}
				}
			}
			start = end + 1;
		}

		if (bestLen == 0) return Collections.emptyList();
		return new ArrayList<>(input.subList(bestStart, bestEnd + 1));
	}
}
