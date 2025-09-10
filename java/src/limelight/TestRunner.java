package limelight;

import java.util.*;

/**
 * Test runner for Limelight code challenges.
 * 
 * @author Mani Rastegari
 */
public class TestRunner {
	private static List<Integer> list(Integer... vals) {
		return Arrays.asList(vals);
	}

	private static void testMaxSum(String name, List<Integer> input) {
		List<Integer> res = IMWUtils.maxSum(input);
		System.out.println("maxSum - " + name);
		System.out.println("  input:  " + input);
		System.out.println("  output: " + res);
	}

	private static void testMinAvg(String name, List<Integer> input) {
		List<Integer> res = IMWUtils.minAvg(input);
		System.out.println("minAvg - " + name);
		System.out.println("  input:  " + input);
		System.out.println("  output: " + res);
	}

	public static void main(String[] args) {
		// Challenge #1 tests (from prompt + additional)
		testMaxSum("example", list(1, 5, null, 1, 2, 2, null, 3)); // expect [1, 5]
		testMinAvg("example", list(1, 5, null, 1, 2, 2, null, 3)); // expect [1, 2, 2]

		testMaxSum("all nulls", list(null, null)); // []
		testMinAvg("all nulls", list(null, null)); // []

		testMaxSum("single window", list(3, 4, 5)); // [3,4,5]
		testMinAvg("single window", list(3, 4, 5)); // [3,4,5]

		testMaxSum("tie sum prefer longer", list(5, null, 2, 3)); // [2,3] sum=5 longer than [5]
		testMinAvg("earliest on tie avg", list(2, 2, null, 1, 3)); // [2,2] avg=2 vs [1,3] avg=2 earliest

		// Challenge #2 tests (TwoSum)
		runTwoSumTests();
	}

	private static void runTwoSumTests() {
		System.out.println("two-sum tests");
		int[] a = new int[]{}; System.out.println("  [] S=0 => " + TwoSum.hasPairSum(a, 0));
		int[] b = new int[]{1}; System.out.println("  [1] S=1 => " + TwoSum.hasPairSum(b, 1));
		int[] c = new int[]{1, 2, 3, 4}; System.out.println("  [1,2,3,4] S=5 => " + TwoSum.hasPairSum(c, 5)); // 1+4
		int[] d = new int[]{-3, 1, 8, 2}; System.out.println("  [-3,1,8,2] S=-1 => " + TwoSum.hasPairSum(d, -1)); // -3+2
		int[] e = new int[]{2, 2}; System.out.println("  [2,2] S=4 => " + TwoSum.hasPairSum(e, 4));
	}
}
