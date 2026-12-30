// This program solves the Coin Change Combination Problem using Recursion and Backtracking It finds all possible ways to make an amount of 10 using coins {2, 3, 5, 6}
package Backtracking;

public class CoinChange_Combination {

	public static void main(String[] args) {
		
		CoinChangeCombination(new int[] {2, 3, 5, 6}, 10, "", 0);
		/* denom -> Available coins: 2, 3, 5, 6
		 * amount -> Target amount = 10
		 * ans -> Stores selected coins
		 * lastDenomIdx -> Index of the last selected coin */
	}
	
	public static void CoinChangeCombination(int[] denom, int amount, String ans, int lastDenomIdx) {
		
		if(amount == 0) { 
			System.out.println(ans); // Print the combination
			return;
		}
		
		for(int i = lastDenomIdx; i < denom.length; i++) { // It checks the available coins starting from the last selected coin
			if(amount >= denom[i]) { // Checks whether the coin value is less than or equal to the remaining amount
				
				// Recursive call
				CoinChangeCombination(denom, amount - denom[i], ans + denom[i], i);
			}
		}
		
	}

}
