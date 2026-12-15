package ex1;
/*
I improved the comments of the code I did with AI :)
Exercise 1 - Matcher

Code smells found:
- Long Method & Comments: The match() method was doing too many things at once (checking lengths, clipping values, and checking the delta) and relied on comments to separate each step.
- Side effects: The loop modified the actual array directly instead of leaving the input untouched.
- Bad order of checks: It clipped the whole actual array before checking if both arrays even had the same length.
- Redundant code: There was an empty constructor that wasn't needed.

Changes made:
- Extract Method: I split the logic into smaller helper methods (hasDifferentLength, clipValues, areAllEntriesWithinDelta, and isWithinDelta) and removed the comments since the method names already explain what the code does.
- Avoided modifying input: In clipValues, I created and returned a new array using Math.min instead of overwriting the original actual array.
- Reorder statements: I moved hasDifferentLength to the start of match() so it returns false right away if the sizes don't match, and deleted the empty constructor.
 */


public class Matcher {

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
		// check lenghts first before doing extra work
		if (hasDifferentLength(expected, actual)) {
			return false;
		}

		int[] clippedActual = clipValues(actual, clipLimit);

		return areAllEntriesWithinDelta(expected, clippedActual, delta);
	}

	private boolean hasDifferentLength(int[] expected, int[] actual) {
		return actual.length != expected.length;
	}

	// use a new array so we dont modify the original input
	private int[] clipValues(int[] values, int clipLimit) {
		int[] clipped = new int[values.length];
		for (int i = 0; i < values.length; i++) {
			clipped[i] = Math.min(values[i], clipLimit);
		}
		return clipped;
	}

	private boolean areAllEntriesWithinDelta(int[] expected, int[] actual, int delta) {
		for (int i = 0; i < actual.length; i++) {
			if (!isWithinDelta(expected[i], actual[i], delta)) {
				return false;
			}
		}
		return true;
	}

	private boolean isWithinDelta(int expectedValue, int actualValue, int delta) {
		return Math.abs(expectedValue - actualValue) <= delta;
	}
}