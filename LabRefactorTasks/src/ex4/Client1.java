package ex4;

import java.io.IOException;
import java.io.Writer;
/*
Exercise 4 - Person & Clients

Code smells found:
- Data Class: Person only had public fields and a constructor without any methods or encapsulation.
- Feature Envy: All four client classes accessed Person's fields directly (first, middle, last) to format the name instead of letting Person handle its own formatting.
- Duplicated Code: Client2, Client3, and Client4 repeated the exact same "Last, First Middle" formatting logic, and all four clients duplicated the null check for the middle name.

Changes made:
- Encapsulate Field: I changed first, middle, and last in Person from public to private final and added getters.
- Move Method & Extract Method: I moved the formatting logic into Person with two clear methods (formatFirstLast and formatLastFirst), overridden toString(), and extracted a small hasMiddleName() helper to remove the repeated null checks.
- Simplified clients: I updated Client1 through Client4 to call Person's new formatting methods instead of building the strings themselves, keeping their public signatures intact so the tests still pass.
 */
public class Client1 {

	public static void printPerson(Writer out, Person person) throws IOException {
		out.write(person.formatFirstLast());
	}
}