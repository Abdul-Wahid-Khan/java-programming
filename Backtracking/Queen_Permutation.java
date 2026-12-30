package Backtracking;

public class Queen_Permutation {
	
	static int count = 0; // Counts the total number of arrangements

	public static void main(String[] args) {
		
		QueenPermutation(new boolean[4], 0, 2, ""); // new boolean[4] -> Creates 4 boxes and qpsf -> Queens placed so far and tq -> Total queens = 2 and ans -> Stores the arrangement

	}
	
	public static void QueenPermutation(boolean[] boxes, int qpsf, int tq, String ans) {
		
		// Base condition
		if(qpsf == tq) {
			count++; // Increase count
			System.out.println(count + ". " + ans); // Print the arrangement
			return;
		}
		
		for(int i = 0; i < boxes.length; i++) { // Checks all 4 boxes one by one
			
			if(boxes[i] == false) { // Checks whether the box is empty
				boxes[i] = true; // Places a queen in that box
				QueenPermutation(boxes, qpsf + 1, tq, ans + "q" + qpsf + "b" + i + " "); // Calls the function again to place the next queen
				boxes[i] = false; // Removes the queen so that the box can be used in another arrangement
			}
	
		}
	}

}
