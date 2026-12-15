/*
Exercise 5 - CsvWriter

Code smells found:
- Divergent Change: CsvWriter mixed two different concerns in the same methods: formatting data according to CSV rules (escaping quotes and joining fields with commas) and printing directly to the console.
- Hardcoded Dependency: System.out was hardcoded across multiple methods, making it impossible to redirect the output to another stream or file.
- Verbose / Manual String Handling: It used manual character-by-character loops and index-based loops instead of standard Java string utilities.

Changes made:
- Extract Method: I separated CSV formatting from output writing by extracting formatLine, formatField, and needsQuotes so each method has a single clear responsibility.
- Introduce Parameter / Constructor Injection: I added a PrintStream field and a CsvWriter(PrintStream out) constructor instead of hardcoding System.out, keeping the default no-arg constructor so existing tests still pass unchanged.
- Simplify Loops and String Handling: I replaced the manual quote-escaping loop with String.replace(), used String.join() to combine fields, and switched to a for-each loop in write().
 */
package ex5;

import java.io.PrintStream;

public class CsvWriter {

	private final PrintStream out;

	// defaults to System.out so exisitng tests still work
	public CsvWriter() {
		this(System.out);
	}

	public CsvWriter(PrintStream out) {
		this.out = out;
	}

	public void write(String[][] lines) {
		if (lines == null) {
			return;
		}
		for (String[] line : lines) {
			out.println(formatLine(line));
		}
	}

	// seperated formatting from printing
	private String formatLine(String[] fields) {
		if (fields == null || fields.length == 0) {
			return "";
		}

		String[] formattedFields = new String[fields.length];
		for (int i = 0; i < fields.length; i++) {
			formattedFields[i] = formatField(fields[i]);
		}
		return String.join(",", formattedFields);
	}

	private String formatField(String field) {
		if (field == null) {
			return "";
		}
		// wrap in quotes and double any internal quotes
		if (needsQuotes(field)) {
			return "\"" + field.replace("\"", "\"\"") + "\"";
		}
		return field;
	}

	private boolean needsQuotes(String field) {
		return field.indexOf(',') != -1 || field.indexOf('"') != -1;
	}
}