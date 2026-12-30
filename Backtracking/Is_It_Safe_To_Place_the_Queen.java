package Backtracking;

public class Is_It_Safe_To_Place_the_Queen {

	public static void main(String[] args) {

	}

	public static boolean isItSafeToPlaceTheQueen(boolean[][] board, int row, int col) {

		// Vertically Upward
		int r = row - 1;
		int c = col;

		while (r >= 0) {
			if (board[r][c]) {
				return false;
			}
			r--;
		}

		// Horizontally Left
		r = row;
		c = col - 1;

		while (c >= 0) {
			if (board[r][c]) {
				return false;
			}
			c--;
		}

		// Diagonally Left
		r = row - 1;
		c = col - 1;

		while (r >= 0 && c >= 0) {
			if (board[r][c]) {
				return false;
			}
			r--;
			c--;
		}

		// Diagonally Right
		r = row - 1;
		c = col + 1;

		while (r >= 0 && c >= board[0].length) {
			if (board[r][c]) {
				return false;
			}
			r--;
			c++;
		}
		
		return true;

	}

}
