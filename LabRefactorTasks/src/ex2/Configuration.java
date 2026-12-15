/*
Exercise 2 - Configuration

Code smells found:
- Duplicated Code: The load() method repeated the same null-check, integer parsing, and positive-value validation three times (for interval, duration, and departure), and also duplicated the modulo check for duration and departure.
- Long Method: All property reading and validation logic was crammed into a single long load() method.
- Reused Temporary Variables: The variables valueString and value were declared at the top and overwritten three different times for unrelated properties.
- Unhandled Parsing Bug: Integer.parseInt() could throw an unchecked NumberFormatException instead of ConfigurationException if a property wasn't a valid number.
- Speculative Generality & Poor Naming: ConfigurationException had unused constructors and auto-generated parameter names (arg0, arg1), and Configuration used a wildcard import (java.util.*).

Changes made:
- Extract Method: I extracted the repeated parsing and validation into two helper methods (parsePositiveInt and parseMultipleOfInterval), keeping the exact same exception messages while eliminating the duplicated blocks and reused temp variables.
- Bug fix (Exception handling): I wrapped Integer.parseInt() in a try-catch block (and added .trim()) so invalid numeric inputs throw a ConfigurationException as expected.
- Dead Code Removal & Rename: I removed the unused constructors in ConfigurationException, renamed arg0/arg1 to message/cause, and replaced the wildcard import with java.util.Properties.
 */
package ex2;

import java.util.Properties;

public class Configuration {
	public int interval;
	public int duration;
	public int departure;

	public void load(Properties props) throws ConfigurationException {
		interval = parsePositiveInt(props, "interval", "monitor interval", "monitor interval");
		duration = parseMultipleOfInterval(props, "duration", "duration", "duration");
		departure = parseMultipleOfInterval(props, "departure", "departure offset", "departure");
	}

	// helper for properties that also need to be divisble by interval
	private int parseMultipleOfInterval(Properties props, String key, String missingMessage, String label)
			throws ConfigurationException {
		int value = parsePositiveInt(props, key, missingMessage, label);
		if ((value % interval) != 0) {
			throw new ConfigurationException(label + " % interval");
		}
		return value;
	}

	// reads a property and checks that its a valid positive int
	private int parsePositiveInt(Properties props, String key, String missingMessage, String label)
			throws ConfigurationException {
		String rawValue = props.getProperty(key);
		if (rawValue == null) {
			throw new ConfigurationException(missingMessage);
		}

		int value;
		try {
			value = Integer.parseInt(rawValue.trim());
		} catch (NumberFormatException e) {
			// avoid throwing an uncheked NumberFormatException
			throw new ConfigurationException(label + " must be a valid integer", e);
		}

		if (value <= 0) {
			throw new ConfigurationException(label + " > 0");
		}

		return value;
	}
}