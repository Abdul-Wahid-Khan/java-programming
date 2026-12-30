// This program uses Backtracking to find all combinations of placing 2 queens in 4 boxes
package Backtracking;

public class Queen_Combination {
	
	static int count = 0;

	public static void main(String[] args) {
		
		QueenCombination(new boolean[4], 0, 2, "", -1);

	}
	
	public static void QueenCombination(boolean[] boxes, int qpsf, int tq, String ans, int lastBoxUsed) { // new boolean[4] -> Creates 4 boxes and qpsf -> Queens placed so far and tq -> Total queens = 2 and ans -> Stores the arrangement and lastBoxUsed -> Index of the last selected box
		
		// Base condition
		if(qpsf == tq) {
			count++;
			System.out.println(count + ". " + ans);
			return;
		}
		
		for(int i = lastBoxUsed + 1; i < boxes.length; i++) { // This loop starts from the next box after the previously selected box To avoid repeating the same combinations in a different order
			
			// Checks whether the box is empty and places a queen
			if(boxes[i] == false) {
				boxes[i] = true;
				
				QueenCombination(boxes, qpsf + 1, tq, ans + "q" + qpsf + "b" + i + " ", i);
				boxes[i] = false; // Backtracking: removes the queen and tries another combination
			}
	
		}
	}

}