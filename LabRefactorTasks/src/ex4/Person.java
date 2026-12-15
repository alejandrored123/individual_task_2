package ex4;

public class Person {
	// made fields private so clients dont access them directly
	private final String last;
	private final String first;
	private final String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	public String getLast() {
		return last;
	}

	public String getFirst() {
		return first;
	}

	public String getMiddle() {
		return middle;
	}

	// moved formating methods here from the client classes
	public String formatFirstLast() {
		if (hasMiddleName()) {
			return first + " " + middle + " " + last;
		}
		return first + " " + last;
	}

	public String formatLastFirst() {
		if (hasMiddleName()) {
			return last + ", " + first + " " + middle;
		}
		return last + ", " + first;
	}

	private boolean hasMiddleName() {
		return middle != null && !middle.isEmpty();
	}

	@Override
	public String toString() {
		return formatLastFirst();
	}
}