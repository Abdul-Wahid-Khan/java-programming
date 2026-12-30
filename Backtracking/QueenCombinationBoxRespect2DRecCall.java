package Backtracking;

public class QueenCombinationBoxRespect2DRecCall {

	public static void main(String[] args) {
		
		queenCombinationBoxRespect2DRecCall(new boolean[2][2], 0, 0, 0, 2, "");
		
	}
	
	public static void queenCombinationBoxRespect2DRecCall(boolean[][] board, int row, int col, int qpsf, int tq, String ans) {
		
		if (qpsf == tq) {
			System.out.println(ans);
			return;
		}
		
		if (col == board[0].length) {
			queenCombinationBoxRespect2DRecCall(board, row + 1, 0, qpsf, tq, ans);
			return;
		}
		
		if (row == board.length) {
			return;
		}
		
		board[row][col] = true;
		queenCombinationBoxRespect2DRecCall(board, row, col + 1, qpsf + 1, tq, ans + "{" + row + "-" + col + "}");
		
		queenCombinationBoxRespect2DRecCall(board, row, col + 1, qpsf, tq, ans);
	}

}
