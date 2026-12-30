// This program solves the Coin Change Permutation Problem using Recursion and Backtracking it finds all possible ways to make amount 10 using coins {2, 3, 5, 6}
package Backtracking;

public class CoinChange_Permutation {
	
	static int count = 0;

	public static void main(String[] args) {
		
		CoinChangePermutation(new int[] {2, 3, 5, 6}, 10, "");

	}
	
	public static void CoinChangePermutation(int[] denom, int amount, String ans) {
		
		if(amount == 0) { 
			count++;
			System.out.println(count + ". " + ans); 
			return;
		}
		
		for(int i = 0; i < denom.length; i++) { 
			if(amount >= denom[i])
			
				CoinChangePermutation(denom, amount - denom[i], ans + denom[i]);
		}
		
	}

}
