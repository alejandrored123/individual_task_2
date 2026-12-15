/*
Exercise 6 - TicTacToe

Code smells found:
- Public Field / Poor Encapsulation: The board field was public and used a mutable legacy StringBuffer instead of hiding the internal representation.
- Magic Numbers & Primitive Obsession: Hardcoded indices (9, 3, 0, 4, 8, 2, 6, -1) and the '-' character were scattered across the methods without named constants.
- Duplicated Code & Comments in winner(): The same three-in-a-row comparison was repeated four times (horizontal, vertical, and two diagonals) and needed comments to separate each section.
- Long Method in suggestMove(): One method mixed two separate steps (searching for a winning move and falling back to the first empty cell) and duplicated the board loop and '-' check.
- Duplicated Constructor Logic: Both constructors initialized board separately instead of chaining constructors.

Changes made:
- Encapsulate Field: Changed board to private final String and isolated board updates in a private helper (placeMark) with constructor chaining.
- Replace Magic Numbers with Constants: Introduced EMPTY, BOARD_SIZE, NO_MOVE, and a WINNING_LINES table listing all 8 winning triplets.
- Extract Method & Consolidate Duplicate Conditional Fragments: Simplified winner() to loop through WINNING_LINES using isWinningLine(), and split suggestMove() into findWinningMove(), findFirstEmptyCell(), and isEmpty().
 */

package ex6;

public class TicTacToe {

	private static final char EMPTY = '-';
	private static final int BOARD_SIZE = 9;
	private static final int NO_MOVE = -1;

	// all posible 3-in-a-row combinations
	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 },
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 },
			{ 0, 4, 8 }, { 2, 4, 6 }
	};

	private final String board;

	public TicTacToe(String board) {
		this.board = board;
	}

	public TicTacToe(String board, int position, char player) {
		this(placeMark(board, position, player));
	}

	// try to find a winning move first, otherwise pick the first free spot
	public int suggestMove(char player) {
		int winningMove = findWinningMove(player);
		if (winningMove != NO_MOVE) {
			return winningMove;
		}
		return findFirstEmptyCell();
	}

	public TicTacToe makeMove(int position, char player) {
		return new TicTacToe(board, position, player);
	}

	public char winner() {
		for (int[] line : WINNING_LINES) {
			char mark = board.charAt(line[0]);
			if (mark != EMPTY && isWinningLine(line, mark)) {
				return mark;
			}
		}
		return EMPTY;
	}

	private int findWinningMove(char player) {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (isEmpty(i) && makeMove(i, player).winner() == player) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private int findFirstEmptyCell() {
		for (int i = 0; i < BOARD_SIZE; i++) {
			if (isEmpty(i)) {
				return i;
			}
		}
		return NO_MOVE;
	}

	private boolean isWinningLine(int[] line, char mark) {
		return board.charAt(line[1]) == mark && board.charAt(line[2]) == mark;
	}

	private boolean isEmpty(int position) {
		return board.charAt(position) == EMPTY;
	}

	// builds a new board string with the players mark placed
	private static String placeMark(String board, int position, char player) {
		StringBuilder updated = new StringBuilder(board);
		updated.setCharAt(position, player);
		return updated.toString();
	}
}