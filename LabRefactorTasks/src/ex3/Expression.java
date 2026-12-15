/*
Exercise 3 - Expression

Code smells found:
- Switch Statements & Type Code: The class used a char field (op) as a type code ('c', '+', '-', '*', '/') and relied on a switch statement inside evaluate() to decide how to compute the result.
- Temporary Fields: Depending on the type of expression, half of the fields were unused (left and right were null for constants, while constant was unused for operations).
- Late Validation: Invalid operators or null operands weren't checked in the constructor and would only fail later when evaluate() was called (or throw a NullPointerException).

Changes made:
- Replace Type Code with State/Strategy & Replace Conditional with Polymorphism: Keeping Expression's public constructors intact so existing tests still work, I delegated evaluation to an internal ExpressionNode hierarchy (ConstantNode and specific operation nodes for +, -, *, and /).
- Pull Up Field: I created an abstract BinaryNode base class to hold left and right so they aren't duplicated across the four operation classes, and constants only store their int value.
- Fail-fast validation: I added checks in the constructor to reject null operands or unsupported operators right when the object is created.
 */
package ex3;

public class Expression {

	private final ExpressionNode root;

	public Expression(int constant) {
		this.root = new ConstantNode(constant);
	}

	public Expression(char op, Expression left, Expression right) {
		if (left == null || right == null) {
			throw new IllegalArgumentException("Operands cannot be null");
		}
		this.root = createBinaryNode(op, left, right);
	}

	public int evaluate() {
		return root.evaluate();
	}

	// pick the right node type insted of using a switch in evaluate()
	private static ExpressionNode createBinaryNode(char op, Expression left, Expression right) {
		switch (op) {
			case '+':
				return new AdditionNode(left, right);
			case '-':
				return new SubtractionNode(left, right);
			case '*':
				return new MultiplicationNode(left, right);
			case '/':
				return new DivisionNode(left, right);
			default:
				throw new IllegalArgumentException("Unsupported operator: " + op);
		}
	}

	private interface ExpressionNode {
		int evaluate();
	}

	private static class ConstantNode implements ExpressionNode {
		private final int value;

		ConstantNode(int value) {
			this.value = value;
		}

		@Override
		public int evaluate() {
			return value;
		}
	}

	// base class so we dont repeat left and right in every operation
	private static abstract class BinaryNode implements ExpressionNode {
		protected final Expression left;
		protected final Expression right;

		BinaryNode(Expression left, Expression right) {
			this.left = left;
			this.right = right;
		}
	}

	private static class AdditionNode extends BinaryNode {
		AdditionNode(Expression left, Expression right) {
			super(left, right);
		}

		@Override
		public int evaluate() {
			return left.evaluate() + right.evaluate();
		}
	}

	private static class SubtractionNode extends BinaryNode {
		SubtractionNode(Expression left, Expression right) {
			super(left, right);
		}

		@Override
		public int evaluate() {
			return left.evaluate() - right.evaluate();
		}
	}

	private static class MultiplicationNode extends BinaryNode {
		MultiplicationNode(Expression left, Expression right) {
			super(left, right);
		}

		@Override
		public int evaluate() {
			return left.evaluate() * right.evaluate();
		}
	}

	private static class DivisionNode extends BinaryNode {
		DivisionNode(Expression left, Expression right) {
			super(left, right);
		}

		@Override
		public int evaluate() {
			return left.evaluate() / right.evaluate();
		}
	}
}